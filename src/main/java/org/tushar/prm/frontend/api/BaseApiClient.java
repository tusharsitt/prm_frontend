package org.tushar.prm.frontend.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.tushar.prm.frontend.core.UserSession;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

/**
 * Shared HTTP foundation for all API client classes.
 *
 * <p>Provides common helpers for JSON serialization, authenticated request
 * building, and error handling. All domain-specific clients extend this class
 * and inherit the {@code post}, {@code postPublic}, {@code get}, and {@code put}
 * helpers.
 *
 * <p>The JWT token is automatically attached from {@link UserSession} via the
 * {@code Authorization: Bearer} header. For unauthenticated calls (e.g., login),
 * use {@link #postPublic(String, Object, Class)} instead.
 */
public abstract class BaseApiClient {

    protected static final String BASE_URL = "http://localhost:8080/v1/api";

    private static final String HEADER_CONTENT_TYPE  = "Content-Type";
    private static final String HEADER_AUTHORIZATION = "Authorization";
    private static final String CONTENT_TYPE_JSON    = "application/json";

    protected final HttpClient httpClient;
    protected final ObjectMapper objectMapper;
    protected final UserSession userSession;

    protected BaseApiClient(UserSession userSession) {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
        this.userSession = userSession;
    }

    // -------------------------------------------------------------------------
    // HTTP helpers — for use by subclasses only
    // -------------------------------------------------------------------------

    /**
     * Performs an unauthenticated POST (e.g., login endpoint).
     *
     * @param path         relative path appended to {@link #BASE_URL}
     * @param requestBody  object serialized to JSON as the request body
     * @param responseType expected response class for deserialization
     * @return deserialized response object
     * @throws ApiException on non-2xx response or network / parse error
     */
    protected <T> T postPublic(String path, Object requestBody, Class<T> responseType) throws ApiException {
        final HttpRequest request = buildRequest(path, requestBody, false);
        return executeAndDeserialize(request, responseType);
    }

    /**
     * Performs an authenticated POST with the current JWT token.
     */
    protected <T> T post(String path, Object requestBody, Class<T> responseType) throws ApiException {
        final HttpRequest request = buildRequest(path, requestBody, true);
        return executeAndDeserialize(request, responseType);
    }

    /**
     * Performs an authenticated GET and deserializes a JSON array response.
     *
     * @param path        relative path appended to {@link #BASE_URL}
     * @param elementType the class of each element in the returned list
     * @return deserialized list of objects
     * @throws ApiException on non-2xx response or network / parse error
     */
    protected <T> List<T> getList(String path, Class<T> elementType) throws ApiException {
        final HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header(HEADER_AUTHORIZATION, bearerToken())
                .GET()
                .build();
        return executeAndDeserializeList(request, elementType);
    }

    /**
     * Performs an authenticated GET and deserializes a single response object.
     */
    protected <T> T get(String path, Class<T> responseType) throws ApiException {
        final HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header(HEADER_AUTHORIZATION, bearerToken())
                .GET()
                .build();
        return executeAndDeserialize(request, responseType);
    }

    /**
     * Performs an authenticated PUT with the current JWT token.
     */
    protected <T> T put(String path, Object requestBody, Class<T> responseType) throws ApiException {
        final String json = serializeBody(requestBody);
        final HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header(HEADER_CONTENT_TYPE, CONTENT_TYPE_JSON)
                .header(HEADER_AUTHORIZATION, bearerToken())
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();
        return executeAndDeserialize(request, responseType);
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    private HttpRequest buildRequest(String path, Object requestBody, boolean authenticated) throws ApiException {
        final String json = serializeBody(requestBody);
        final HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header(HEADER_CONTENT_TYPE, CONTENT_TYPE_JSON)
                .POST(HttpRequest.BodyPublishers.ofString(json));

        if (authenticated) {
            builder.header(HEADER_AUTHORIZATION, bearerToken());
        }
        return builder.build();
    }

    private String serializeBody(Object body) throws ApiException {
        try {
            return objectMapper.writeValueAsString(body);
        } catch (JsonProcessingException e) {
            throw new ApiException("Failed to serialize request body", e);
        }
    }

    private <T> T executeAndDeserialize(HttpRequest request, Class<T> responseType) throws ApiException {
        try {
            final HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return objectMapper.readValue(response.body(), responseType);
            }

            throw new ApiException(extractErrorMessage(response.body(), response.statusCode()));

        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiException("Unable to reach the server. Please check your connection.", e);
        }
    }

    private <T> List<T> executeAndDeserializeList(HttpRequest request, Class<T> elementType) throws ApiException {
        try {
            final HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return objectMapper.readValue(response.body(),
                        objectMapper.getTypeFactory().constructCollectionType(List.class, elementType));
            }

            throw new ApiException(extractErrorMessage(response.body(), response.statusCode()));

        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiException("Unable to reach the server. Please check your connection.", e);
        }
    }


    /**
     * Attempts to extract a human-readable message from the error response body.
     * Falls back to a generic status-code message if the body is not JSON.
     */
    private String extractErrorMessage(String body, int statusCode) {
        try {
            final JsonNode node = objectMapper.readTree(body);
            if (node.has("message")) {
                return node.get("message").asText();
            }
            if (node.has("error")) {
                return node.get("error").asText();
            }
        } catch (Exception ignored) {
            // Body is not JSON; fall through to generic message
        }
        return "Server returned status " + statusCode;
    }

    private String bearerToken() {
        final String token = userSession.getAccessToken();
        return token != null ? "Bearer " + token : "";
    }
}
