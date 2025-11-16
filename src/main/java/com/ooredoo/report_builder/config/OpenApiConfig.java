package com.ooredoo.report_builder.config;


import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@OpenAPIDefinition(
    info = @Info(
        title = "OpenApi specification for ooredoo Project",
        version = "0.1",
        description = "OpenAPI documentation for security",
        contact = @Contact(name = "iheb Ayari", email = "iheb.ayari@esprit.tn"),
        license = @License(name = "ooredoo license")
    ),
    security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(
        name = "bearerAuth",              // nom réutilisé dans @SecurityRequirement
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER      // Authorization: Bearer <token>
)
public class OpenApiConfig {}
