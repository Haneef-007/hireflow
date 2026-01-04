package com.example.hireflow.model.enums;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@Getter
public enum ResourceType {

    ADMIN("admin", "ADMIN"),
        EMPLOYEE("Emp","EMP"),
    CANDIDATE("Candidate","CANDIDATE"),
    ORGANIZATION("org","ORG"),
    JOB("job","JOB"),
    RESUME("resume","RESUME"),
    JOBAPPLICATION("jobapplication","JOBAPPLICATION"),
    UNDEFINED("", "");

    private final String value;
    private final String persistValue;

    public String value() {
        return this.value;
    }

    public String persistValue() {
        return this.persistValue;
    }

    public static ResourceType fromValue(final String value) throws Exception {
        ResourceType type = byValue(value);
        if (type != UNDEFINED)
            return type;
        throw new Exception("Error undefined");
    }

    public static ResourceType byValue(final String value) {
        if (StringUtils.isNotEmpty(value)) {
            for (ResourceType type : values()) {
                if (value.equalsIgnoreCase(type.name())
                        || value.equalsIgnoreCase(type.value())
                        || value.equalsIgnoreCase(type.persistValue())) {
                    return type;
                }
            }
        }
        return UNDEFINED;
    }
}
