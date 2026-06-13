package org.tushar.prm.frontend.dto.auth;

public class RegisterResponse {

    private Integer userId;
    private String username;
    private String message;

    public RegisterResponse() {}

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
