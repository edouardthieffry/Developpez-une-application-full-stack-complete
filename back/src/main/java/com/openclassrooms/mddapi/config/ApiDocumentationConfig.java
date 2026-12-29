package com.openclassrooms.mddapi.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
                title = "MDD API",
                version = "1.0.0",
                description = """
                        API for accounts, subjects, posts and comments.

                        **Authentication flow**
                        1. Call `POST /api/auth/register` to create an account, or `POST /api/auth/login` to sign in.
                        2. Copy the `token` value returned in the JSON response.
                        3. In Swagger UI, select **Authorize** and enter the token. Protected requests use the
                           `Authorization: Bearer <token>` header automatically.
                        4. The access token expires after 24 hours; sign in again to obtain another token.

                        Registration and login are public. User profile, subject listing, subscription management,
                        feed, post reading, post creation and comment creation require a valid bearer token.
                        """
        )
)
public class ApiDocumentationConfig {
}
