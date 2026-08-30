package com.franciscotrabucco.practice.api.support.factory;

import com.franciscotrabucco.practice.api.support.builder.CreateUserRequestBuilder;

import static com.franciscotrabucco.practice.api.support.builder.CreateUserRequestBuilder.aUser;

public final class CreateUserRequests {

    private CreateUserRequests() {
    }

    public static CreateUserRequestBuilder validUser() {
        return aUser();
    }

    public static CreateUserRequestBuilder invalidEmailUser() {
        return aUser()
                .withEmail("invalid-email");
    }
}
