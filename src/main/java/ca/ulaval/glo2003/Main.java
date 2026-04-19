package ca.ulaval.glo2003;

import ca.ulaval.glo2003.api.exceptionmappers.FavoriteExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.OfferExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.ProductExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.SellerExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.InvalidQueryParameterExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestDeserializationExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestValidationExceptionMapper;
import ca.ulaval.glo2003.config.ServerConfiguration;
import ca.ulaval.glo2003.infrastructure.extensions.DependencyBinder;

import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.net.URI;

public class Main {

  public static void startServer() {
    int port = ServerConfiguration.resolveListeningPort();
    String baseUri = "http://" + ServerConfiguration.HOST + ":" + port + "/";

    final ResourceConfig rc =
        new ResourceConfig()
            .packages("ca.ulaval.glo2003.api.resources")
            .register(new DependencyBinder())
            .register(RequestDeserializationExceptionMapper.class)
            .register(InvalidQueryParameterExceptionMapper.class)
            .register(RequestValidationExceptionMapper.class)
            .register(ProductExceptionMapper.class)
            .register(SellerExceptionMapper.class)
            .register(OfferExceptionMapper.class)
            .register(FavoriteExceptionMapper.class);

    GrizzlyHttpServerFactory.createHttpServer(URI.create(baseUri), rc);
    System.out.printf("Jersey app started with endpoints available at %s%n", baseUri);
  }

  public static void main(String[] args) {
    startServer();
  }
}
