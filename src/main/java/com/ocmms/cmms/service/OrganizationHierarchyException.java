package com.ocmms.cmms.service;

import java.io.Serial;

public class OrganizationHierarchyException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String errorKey;

    public OrganizationHierarchyException(String message, String errorKey) {
        super(message);
        this.errorKey = errorKey;
    }

    public String getErrorKey() {
        return errorKey;
    }
}
