package org.tushar.prm.frontend.dto.skill;

import org.tushar.prm.frontend.dto.employee.enums.SkillCategory;


public class SkillResponse {

    private Integer id;
    private String name;
    private SkillCategory category;

    public SkillResponse() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public SkillCategory getCategory() { return category; }
    public void setCategory(SkillCategory category) { this.category = category; }
}
