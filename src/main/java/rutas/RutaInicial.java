package rutas;

import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.eclipse.microprofile.config.inject.ConfigProperty;


@RegisterForReflection
@ApplicationScoped
public class RutaInicial extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        onException().handled(true)
                .log("Ha ocurrido una excepcion: ${exception}")
                        .end();

        from("direct:rutaInicial")
                .removeHeaders("*")
                .setHeader(Exchange.HTTP_METHOD, constant("POST"))
                .setHeader(Exchange.CONTENT_TYPE, constant("application/json"))
                .to(configProperty)
                .log("Respuesta del endpoint: ${body}")
                .end();
    }
}
