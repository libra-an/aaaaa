package com.beeknowledge.model.enums;

public enum Role {
    USER, ADMIN;

    public boolean isAdmin() {
        return this == ADMIN;
    }

    public boolean isUser() {
        return this == USER;
    }
}

