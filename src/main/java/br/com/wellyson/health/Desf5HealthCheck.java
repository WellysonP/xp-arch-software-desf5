package br.com.wellyson.health;

import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Liveness
@ApplicationScoped
@Path("/health")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Health")
public class Desf5HealthCheck implements HealthCheck {

    @Override
    @GET
    @Operation(summary = "Health check da aplicação")
    public HealthCheckResponse call() {
        return HealthCheckResponse.builder()
            .name("XP BootCamp DESF5 Service API") 
            .up()
            .withData("status", "UP")
            .build();
    }
}
