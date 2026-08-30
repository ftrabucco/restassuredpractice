package com.franciscotrabucco.practice.api.support.builder;

import com.franciscotrabucco.practice.api.model.CreateUserRequest;

public class CreateUserRequestBuilder {
    private String name = "New User";
    private String email = "new.user@example.com";
    private String role = "QA_AUTOMATION";

    public static CreateUserRequestBuilder aUser() {
        return new CreateUserRequestBuilder();
    }

    public CreateUserRequestBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public CreateUserRequestBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public CreateUserRequestBuilder withRole(String role) {
        this.role = role;
        return this;
    }

    public CreateUserRequest build() {
        return new CreateUserRequest(name, email, role);
    }
}
