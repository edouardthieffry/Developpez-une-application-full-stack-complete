package com.openclassrooms.mddapi.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.openclassrooms.mddapi.dto.ApiError;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ApiSecurityErrorHandlerTest {
    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();
    private final ApiSecurityErrorHandler handler = new ApiSecurityErrorHandler(objectMapper);

    @Test
    void authenticationFailureUsesGenericJsonAndCorrelationId() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/users/me");
        MockHttpServletResponse response = new MockHttpServletResponse();

        handler.commence(request, response, new BadCredentialsException("Bearer secret-token"));

        ApiError body = objectMapper.readValue(response.getContentAsByteArray(), ApiError.class);
        assertEquals(HttpStatus.UNAUTHORIZED.value(), response.getStatus());
        assertEquals("Authentification requise.", body.message());
        assertFalse(response.getContentAsString().contains("secret-token"));
        assertNotNull(body.requestId());
        assertEquals(body.requestId(), response.getHeader("X-Request-Id"));
    }
}
