package com.agroflow.irrigation.platform.u202415551.shared.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationError;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public final class ProblemDetailFromApplicationErrorAssembler {

    private static final String MESSAGES_BASENAME = "messages";

    private ProblemDetailFromApplicationErrorAssembler() {
    }

    public static ProblemDetail toProblemDetailFromApplicationError(ApplicationError error) {
        var status = toStatusFromErrorCode(error.code());
        var message = toLocalizedMessage(error);
        var problemDetail = ProblemDetail.forStatusAndDetail(status, message);
        problemDetail.setType(URI.create("/api/v1/errors/" + error.code().toLowerCase(Locale.ROOT).replace('_', '-')));
        problemDetail.setProperty("code", error.code());
        problemDetail.setProperty("message", message);
        if (error.details() != null && !error.details().isBlank()) {
            problemDetail.setProperty("details", error.details());
        }
        return problemDetail;
    }

    public static ResponseEntity<ProblemDetail> toResponseFromApplicationError(ApplicationError error) {
        var problemDetail = toProblemDetailFromApplicationError(error);
        return ResponseEntity.status(problemDetail.getStatus()).body(problemDetail);
    }

    public static HttpStatusCode toStatusFromErrorCode(String errorCode) {
        return switch (errorCode) {
            case "VALIDATION_ERROR" -> HttpStatus.BAD_REQUEST;
            case String s when s.endsWith("_NOT_FOUND") -> HttpStatus.NOT_FOUND;
            case String s when s.endsWith("_CONFLICT") -> HttpStatus.CONFLICT;
            case String s when s.endsWith("_UNPROCESSABLE") -> HttpStatusCode.valueOf(422);
            default -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
    }

    private static String toLocalizedMessage(ApplicationError error) {
        var specificKey = "error.%s.message".formatted(error.code().toLowerCase(Locale.ROOT).replace('_', '-'));
        var specific = lookup(specificKey, error.details());
        if (specific != null) {
            return specific;
        }
        var genericKey = switch (error.code()) {
            case "VALIDATION_ERROR" -> "error.validation.message";
            case "UNEXPECTED_ERROR" -> "error.unexpected.message";
            default -> "error.generic.message";
        };
        var generic = lookup(genericKey, error.details());
        return generic != null ? generic : error.message();
    }

    private static String lookup(String key, Object... args) {
        try {
            var bundle = ResourceBundle.getBundle(MESSAGES_BASENAME, LocaleContextHolder.getLocale());
            return bundle.containsKey(key) ? MessageFormat.format(bundle.getString(key), args) : null;
        } catch (MissingResourceException ex) {
            return null;
        }
    }
}
