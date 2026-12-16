package co.com.plazoleta.api.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.ArraySchema;
import io.swagger.v3.oas.models.media.ObjectSchema;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {

        Contact contact = new Contact();
        contact.setName("Reto Backend");
        contact.setEmail("dev@gmail.com");
        contact.setUrl("https://dev.com");

        Info info = new Info();
        info.setTitle("API Restaurantes - Plazoleta Comidas");
        info.version("v1.0.0");
        info.contact(contact);
        info.description(DESCRIPCION);

        Server local = new Server();
        local.url("http://localhost:8081/plazoleta-restaurantes");
        local.setDescription("Url del servidor en ambiente local");

        Schema<?> respuestaErrorSchema = new ObjectSchema()
                .name("RespuestaError")
                .description("Estructura estándar de respuesta para errores")
                .addProperty("codigo", new StringSchema()
                        .example("CAMPOS_INVALIDOS"))
                .addProperty("descripcion", new StringSchema()
                        .example("Uno o más campos de la solicitud son inválidos"))
                .addProperty("campos", new ArraySchema()
                        .items(new StringSchema())
                        .example(List.of("El precio debe ser mayor a 0"))
                );

        return new OpenAPI()
                .info(info)
                .addServersItem(local)
                .addSecurityItem(new SecurityRequirement()
                        .addList("bearerAuth"))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT"))
                        .addSchemas("RespuestaError", respuestaErrorSchema)
                );
    }

    public static final String DESCRIPCION =
            """
            <div style="border: 1px solid #ccc; padding: 10px; background-color: #f9f9f9;">
                <p style="text-align: center;">Esta API permite la gestión de restaurantes como la creación de restaurantes validando que no existan previamente en el sistema.</p>
                <p style="text-align: center;">La API está documentada utilizando OpenAPI y Swagger, proporcionando una interfaz interactiva para explorar y probar los endpoints disponibles.</p>
                <details>
                    <summary style="font-size: larger; font-weight: bold;">Códigos de Error</summary>
                    <h2 style="text-align: center;">Códigos de Error</h2>
                    <ul>
                      <li><strong>CAMPOS_INVALIDOS</strong> - Los campos ingresados son inválidos</li>
                      <li><strong>ERROR_SERVICIO_EXTERNO</strong> - Servicio no disponible temporalmente</li>
                      <li><strong>USUARIO_NO_ENCONTRADO</strong> - El usuario no se encuentra registrado</li>
                      <li><strong>USUARIO_NO_ES_PROPIETARIO</strong> - El usuario debe ser propietario</li>
                      <li><strong>PROPIETARIO_YA_TIENE_RESTAURANTE</strong> - El propietario ya tiene un restaurante registrado</li>
                      <li><strong>RESTAURANTE_YA_EXISTE</strong> - El restaurante ya se encuentra registrado</li>
                    </ul>
                </details>
            </div>
            """;
}