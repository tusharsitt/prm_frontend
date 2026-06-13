package org.tushar.prm.frontend.dto.ai;

public class MatchedCandidate {
    private int userId;
    private String fullName;
    private String reason;
    private int suggestedAllocationPercent;
    private int freeCapacityPercent;

    public MatchedCandidate() {}

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public int getSuggestedAllocationPercent() { return suggestedAllocationPercent; }
    public void setSuggestedAllocationPercent(int suggestedAllocationPercent) { this.suggestedAllocationPercent = suggestedAllocationPercent; }
    public int getFreeCapacityPercent() { return freeCapacityPercent; }
    public void setFreeCapacityPercent(int freeCapacityPercent) { this.freeCapacityPercent = freeCapacityPercent; }
}
