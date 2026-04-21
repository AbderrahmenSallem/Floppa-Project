package ca.ulaval.glo2003.monitoring;

import io.sentry.Sentry;

public final class SentryBootstrap {

  private static volatile boolean sentryEnabled;

  private SentryBootstrap() {}

  /**
   * Initialise Sentry uniquement si {@code SENTRY_DSN} est défini et non vide. Sinon l'application
   * fonctionne sans reporting (aucune dépendance runtime bloquante).
   */
  public static void initFromEnvironment() {
    String dsn = System.getenv("SENTRY_DSN");
    if (dsn == null || dsn.isBlank()) {
      return;
    }
    Sentry.init(
        options -> {
          options.setDsn(dsn.trim());
          String env = System.getenv("SENTRY_ENVIRONMENT");
          if (env != null && !env.isBlank()) {
            options.setEnvironment(env.trim());
          }
        });
    sentryEnabled = true;
  }

  public static boolean isSentryEnabled() {
    return sentryEnabled;
  }
}
