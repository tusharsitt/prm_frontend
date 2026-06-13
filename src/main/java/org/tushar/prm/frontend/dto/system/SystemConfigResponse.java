package org.tushar.prm.frontend.dto.system;

import org.tushar.prm.frontend.dto.system.enums.ValueType;

public class SystemConfigResponse {

    private String key;
    private String value;
    private ValueType valueType;
    private String description;
    private String updatedBy;
    private String updatedAt;

    public SystemConfigResponse() {}

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public ValueType getValueType() { return valueType; }
    public void setValueType(ValueType valueType) { this.valueType = valueType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
