package ca.ulaval.glo2003.monitoring;

import jakarta.ws.rs.core.Response;

import io.sentry.Sentry;

public final class ErrorReporting {

  private ErrorReporting() {}

  /** Envoie l'exception à Sentry lorsque le traitement métier renvoie une erreur serveur (5xx). */
  public static void captureServerError(Throwable throwable, Response.Status status) {
    if (!SentryBootstrap.isSentryEnabled()) {
      return;
    }
    if (status.getFamily() != Response.Status.Family.SERVER_ERROR) {
      return;
    }
    Sentry.captureException(throwable);
  }

  /** Erreurs non gérées par un mapper métier (ex.: bug, runtime). */
  public static void captureUnhandled(Throwable throwable) {
    if (!SentryBootstrap.isSentryEnabled()) {
      return;
    }
    Sentry.captureException(throwable);
  }
}
