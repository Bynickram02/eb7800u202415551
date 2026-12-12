package com.agroflow.irrigation.platform.u202415551.shared.interfaces.rest;

import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202415551.shared.application.result.ApplicationErrorException;
import com.agroflow.irrigation.platform.u202415551.shared.interfaces.rest.transform.ProblemDetailFromApplicationErrorAssembler;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.text.MessageFormat;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * @author Nickolas Ramirez
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        var details = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .reduce((a, b) -> a + "; " + b)
                .orElse(resolveMessage("validation.request.failed"));
        return toResponse(ApplicationError.validationError("request-body", details));
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        return toResponse(ApplicationError.validationError("request-body", resolveMessage("validation.request.malformed")));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleIllegalArgument(IllegalArgumentException ex) {
        return toResponse(ApplicationError.validationError("request-argument", resolveMessage(ex.getMessage())));
    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<Object> handleOptimisticLock(OptimisticLockingFailureException ex) {
        return toResponse(ApplicationError.conflict("concurrency", "Concurrent modification"));
    }

    @ExceptionHandler(ApplicationErrorException.class)
    public ResponseEntity<Object> handleApplicationError(ApplicationErrorException ex) {
        return toResponse(ex.getError());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleUnexpected(Exception ex) {
        return toResponse(ApplicationError.unexpected("global-exception-handler", ex.getMessage()));
    }

    private ResponseEntity<Object> toResponse(ApplicationError error) {
        ProblemDetail problemDetail = ProblemDetailFromApplicationErrorAssembler.toProblemDetailFromApplicationError(error);
        return ResponseEntity.status(problemDetail.getStatus()).body(problemDetail);
    }

    private String resolveMessage(String key) {
        if (key == null) {
            return resolveMessage("validation.request.failed");
        }
        try {
            var bundle = ResourceBundle.getBundle("messages", LocaleContextHolder.getLocale());
            return bundle.containsKey(key) ? MessageFormat.format(bundle.getString(key), new Object[0]) : key;
        } catch (MissingResourceException ex) {
            return key;
        }
    }
}
