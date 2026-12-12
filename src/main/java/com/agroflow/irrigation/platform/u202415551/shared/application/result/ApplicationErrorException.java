package com.agroflow.irrigation.platform.u202415551.shared.application.result;

import lombok.Getter;

@Getter
public class ApplicationErrorException extends RuntimeException {

    private final transient ApplicationError error;

    public ApplicationErrorException(ApplicationError error) {
        super(error.message());
        this.error = error;
    }
}
