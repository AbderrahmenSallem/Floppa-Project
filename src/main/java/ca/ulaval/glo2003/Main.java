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
  public static final String BASE_URI = "http://0.0.0.0:8080/";

  public static void startServer() {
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

    GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
  }

  public static void main(String[] args) {
    startServer();
    System.out.printf("Jersey app started with endpoints available at %s%n", BASE_URI);
  }
}
