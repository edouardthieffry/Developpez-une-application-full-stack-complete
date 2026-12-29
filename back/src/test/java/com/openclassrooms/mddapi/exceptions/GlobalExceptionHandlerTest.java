package com.openclassrooms.mddapi.exceptions;

import com.openclassrooms.mddapi.dto.ApiError;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class GlobalExceptionHandlerTest {
    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void unexpectedErrorsReturnGenericMessageAndRequestId() {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/posts/12");
        var result = handler.handleUnexpected(new IllegalStateException("Sensitive database detail"), request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, result.getStatusCode());
        assertEquals("Une erreur interne est survenue.", result.getBody().message());
        assertNotNull(result.getBody().requestId());
        assertEquals(result.getBody().requestId(), result.getHeaders().getFirst("X-Request-Id"));
        assertNotEquals("Sensitive database detail", result.getBody().message());
    }
}
