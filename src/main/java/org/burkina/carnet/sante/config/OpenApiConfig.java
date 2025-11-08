package org.burkina.carnet.sante.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuration Swagger/OpenAPI pour la documentation de l'API
 * Inclut la configuration JWT Bearer Token pour l'authentification
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI mocardOpenAPI() {
        // Définir le schéma de sécurité JWT Bearer
        final String securitySchemeName = "bearerAuth";
        
        return new OpenAPI()
            .info(new Info()
                .title("MOCARD Clean API")
                .description("""
                    API REST pour le Système d'Information de Santé (SIS) MOCARD du Burkina Faso.
                    
                    ## Authentification
                    Cette API utilise JWT (JSON Web Token) pour l'authentification.
                    
                    ### Obtenir un token :
                    1. Appelez POST /api/auth/login avec vos identifiants
                    2. Récupérez le token JWT de la réponse
                    3. Cliquez sur le bouton "Authorize" ci-dessous
                    4. Entrez : `Bearer <votre_token>`
                    5. Tous vos appels API utiliseront automatiquement ce token
                    
                    ### Exemple de token :
                    ```
                    Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
                    ```
                    """)
                .version("1.0.0")
                .contact(new Contact()
                    .name("MOCARD Development Team")
                    .email("support@mocard.bf")
                    .url("https://mocard.bf"))
                .license(new License()
                    .name("MIT License")
                    .url("https://opensource.org/licenses/MIT")))
            .servers(List.of(
                new Server()
                    .url("http://localhost:8081")
                    .description("Serveur de développement"),
                new Server()
                    .url("https://api.mocard.bf")
                    .description("Serveur de production")
            ))
            // Ajouter le schéma de sécurité JWT
            .components(new Components()
                .addSecuritySchemes(securitySchemeName,
                    new SecurityScheme()
                        .name(securitySchemeName)
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")
                        .description("Entrez le token JWT. Format: Bearer {token}")
                )
            )
            // Appliquer la sécurité globalement (sauf pour les endpoints publics)
            .addSecurityItem(new SecurityRequirement().addList(securitySchemeName));
    }
}
