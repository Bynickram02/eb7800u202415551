package com.agroflow.irrigation.platform.u202415551.shared.application.result;

public record ApplicationError(String code, String message, String details) {

    public ApplicationError(String code, String message) {
        this(code, message, null);
    }

    public static ApplicationError validationError(String fieldOrConcept, String reason) {
        return new ApplicationError("VALIDATION_ERROR", "Validation failed: %s".formatted(fieldOrConcept), reason);
    }

    public static ApplicationError notFound(String resourceType, String identifier) {
        return new ApplicationError(
                "%s_NOT_FOUND".formatted(resourceType.toUpperCase()),
                "%s not found: %s".formatted(resourceType, identifier),
                null);
    }

    public static ApplicationError conflict(String resource, String reason) {
        return new ApplicationError("%s_CONFLICT".formatted(resource.toUpperCase()), reason, null);
    }

    public static ApplicationError unprocessable(String resource, String reason) {
        return new ApplicationError("%s_UNPROCESSABLE".formatted(resource.toUpperCase()), reason, null);
    }

    public static ApplicationError unexpected(String context, String reason) {
        return new ApplicationError("UNEXPECTED_ERROR", "Unexpected error in %s".formatted(context), reason);
    }
}
