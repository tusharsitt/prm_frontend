package org.tushar.prm.frontend.dto.system;

import org.tushar.prm.frontend.dto.system.enums.ValueType;

public class UpdateSystemConfigRequest {

    private final String value;
    private final ValueType valueType;
    private final String description;

    public UpdateSystemConfigRequest(String value, ValueType valueType, String description) {
        this.value = value;
        this.valueType = valueType;
        this.description = description;
    }

    public String getValue() { return value; }
    public ValueType getValueType() { return valueType; }
    public String getDescription() { return description; }
}
