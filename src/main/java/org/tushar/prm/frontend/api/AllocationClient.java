package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.manager.CreateAllocationRequest;
import org.tushar.prm.frontend.dto.timesheet.AllocationResponse;

public class AllocationClient extends BaseApiClient {

    public AllocationClient(UserSession userSession) {
        super(userSession);
    }

    public AllocationResponse createAllocation(CreateAllocationRequest request) throws ApiException {
        return post("/allocations", request, AllocationResponse.class);
    }

    public void endAllocation(int allocationId) throws ApiException {
        post("/allocations/" + allocationId + "/actions/end", "{}", Void.class);
    }

    public java.util.List<AllocationResponse> getAllAllocations() throws ApiException {
        return getList("/allocations", AllocationResponse.class);
    }
}
