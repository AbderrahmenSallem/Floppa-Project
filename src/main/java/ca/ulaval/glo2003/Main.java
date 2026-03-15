package ca.ulaval.glo2003;

import ca.ulaval.glo2003.api.exceptionmappers.OfferExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.ProductExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.SellerExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.InvalidQueryParameterExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestDeserializationExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestValidationExceptionMapper;
import ca.ulaval.glo2003.infrastructure.extensions.DependencyBinder;

import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.net.URI;

public class Main {

  private static final String HOST = "0.0.0.0";
  private static final int DEFAULT_PORT = 8080;

  public static void startServer() {
    int port = getServerPort();
    String baseUri = "http://" + HOST + ":" + port + "/";

    final ResourceConfig rc =
        new ResourceConfig()
            .packages("ca.ulaval.glo2003.api.resources")
            .register(new DependencyBinder())
            .register(RequestDeserializationExceptionMapper.class)
            .register(InvalidQueryParameterExceptionMapper.class)
            .register(RequestValidationExceptionMapper.class)
            .register(ProductExceptionMapper.class)
            .register(SellerExceptionMapper.class)
            .register(OfferExceptionMapper.class);

    GrizzlyHttpServerFactory.createHttpServer(URI.create(baseUri), rc);
    System.out.printf("Jersey app started with endpoints available at %s%n", baseUri);
  }

  private static int getServerPort() {
    String portEnv = System.getenv("PORT");
    if (portEnv == null || portEnv.isBlank()) {
      return DEFAULT_PORT;
    }
    try {
      return Integer.parseInt(portEnv.trim());
    } catch (NumberFormatException e) {
      return DEFAULT_PORT;
    }
  }

  public static void main(String[] args) {
    startServer();
  }
}
