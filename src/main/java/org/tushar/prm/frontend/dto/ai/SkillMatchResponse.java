package org.tushar.prm.frontend.dto.ai;

import java.util.List;

public class SkillMatchResponse {
    private List<MatchedCandidate> candidates;
    private String disclaimer;

    public SkillMatchResponse() {}

    public List<MatchedCandidate> getCandidates() { return candidates; }
    public void setCandidates(List<MatchedCandidate> candidates) { this.candidates = candidates; }
    public String getDisclaimer() { return disclaimer; }
    public void setDisclaimer(String disclaimer) { this.disclaimer = disclaimer; }
}
