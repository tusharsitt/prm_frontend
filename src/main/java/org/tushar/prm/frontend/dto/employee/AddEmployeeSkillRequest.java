package org.tushar.prm.frontend.dto.employee;


public class AddEmployeeSkillRequest {

    private final String skillName;
    private final String category;
    private final String proficiency;

    public AddEmployeeSkillRequest(String skillName, String category, String proficiency) {
        this.skillName = skillName;
        this.category = category;
        this.proficiency = proficiency;
    }

    public String getSkillName() { return skillName; }
    public String getCategory() { return category; }
    public String getProficiency() { return proficiency; }
}
