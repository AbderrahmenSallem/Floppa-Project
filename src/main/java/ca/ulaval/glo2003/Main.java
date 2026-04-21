package ca.ulaval.glo2003;

import ca.ulaval.glo2003.api.exceptionmappers.FavoriteExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.OfferExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.ProductExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.SellerExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.UnhandledThrowableMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.InvalidQueryParameterExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestDeserializationExceptionMapper;
import ca.ulaval.glo2003.api.exceptionmappers.requests.RequestValidationExceptionMapper;
import ca.ulaval.glo2003.config.ServerConfiguration;
import ca.ulaval.glo2003.infrastructure.extensions.DependencyBinder;
import ca.ulaval.glo2003.monitoring.SentryBootstrap;

import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.net.URI;

import io.sentry.Sentry;

public class Main {

  public static void startServer() {
    SentryBootstrap.initFromEnvironment();

    // Une seule fois pour valider Sentry : SENTRY_DSN + SENTRY_TRIGGER_TEST_EVENT=true puis retirer
    // la variable.
    if (SentryBootstrap.isSentryEnabled()
        && Boolean.parseBoolean(System.getenv("SENTRY_TRIGGER_TEST_EVENT"))) {
      Sentry.captureException(
          new IllegalStateException(
              "Sentry connectivity test (TP4) — retirer SENTRY_TRIGGER_TEST_EVENT"));
    }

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
            .register(FavoriteExceptionMapper.class)
            .register(UnhandledThrowableMapper.class);

    GrizzlyHttpServerFactory.createHttpServer(URI.create(baseUri), rc);
    System.out.printf("Jersey app started with endpoints available at %s%n", baseUri);
  }

  public static void main(String[] args) {
    startServer();
  }
}
