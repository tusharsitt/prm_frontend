package org.tushar.prm.frontend.dto.employee;

import org.tushar.prm.frontend.dto.employee.enums.Proficiency;
import org.tushar.prm.frontend.dto.employee.enums.SkillCategory;


public class EmployeeSkillResponse {

    private Integer skillId;
    private String skillName;
    private SkillCategory category;
    private Proficiency proficiency;

    public EmployeeSkillResponse() {}

    public Integer getSkillId() { return skillId; }
    public void setSkillId(Integer skillId) { this.skillId = skillId; }

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public SkillCategory getCategory() { return category; }
    public void setCategory(SkillCategory category) { this.category = category; }

    public Proficiency getProficiency() { return proficiency; }
    public void setProficiency(Proficiency proficiency) { this.proficiency = proficiency; }
}
