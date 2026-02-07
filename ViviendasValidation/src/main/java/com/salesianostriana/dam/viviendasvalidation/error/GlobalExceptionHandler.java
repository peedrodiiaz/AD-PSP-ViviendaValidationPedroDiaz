package com.salesianostriana.dam.viviendasvalidation.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler
{
    private final MessageSource messageSource;

    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Error de validación"
        );
        List <ApiValidationSubError>subErrors = ex.getBindingResult().getAllErrors().stream()
                .map(error -> ApiValidationSubError.from(error, messageSource))
                .toList();
        pd.setProperty("invalid-params", subErrors);

        return  ResponseEntity.status(pd.getStatus()).body(pd);
    }

    @Builder
    record  ApiValidationSubError(
            String object,
            String message,
            @JsonInclude (JsonInclude.Include.NON_NULL)
            String field,
            @JsonInclude (JsonInclude.Include.NON_NULL)
            Object rejectedValue
    ){
        public ApiValidationSubError(String object, String message) {
            this(object, message, null, null);
        }
        public  static  ApiValidationSubError from (ObjectError error, MessageSource messageSource){
            ApiValidationSubError result = null;

            String message = messageSource.getMessage(error, LocaleContextHolder.getLocale());

            if (error instanceof FieldError fieldError){
                result = ApiValidationSubError.builder()
                        .object(error.getObjectName())
                        .message(message)
                        .field(fieldError.getField())
                        .rejectedValue(fieldError.getRejectedValue())
                        .build();
            }else {
                result = ApiValidationSubError.builder()
                        .object(error.getObjectName())
                        .message(message)
                        .build();
            }
            return result;

        }

    }
}
