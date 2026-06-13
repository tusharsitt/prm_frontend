package org.tushar.prm.frontend.dto.ai;

public class RiskSummaryResponse {
    private String projectName;
    private String summary;
    private String disclaimer;

    public RiskSummaryResponse() {}

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getDisclaimer() { return disclaimer; }
    public void setDisclaimer(String disclaimer) { this.disclaimer = disclaimer; }
}
