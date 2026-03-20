package ca.ulaval.glo2003.config;

/** Runtime HTTP server binding: host and port from environment (TP3 CD). */
public final class ServerConfiguration {

  public static final String HOST = "0.0.0.0";
  private static final int DEFAULT_PORT = 8080;

  private ServerConfiguration() {}

  /**
   * Reads {@code PORT} from the environment; falls back to 8080 if unset, blank, or not a valid
   * integer.
   */
  public static int resolveListeningPort() {
    String portEnv = System.getenv("PORT");
    if (portEnv == null || portEnv.isBlank()) {
      return DEFAULT_PORT;
    }
    try {
      return Integer.parseInt(portEnv.trim());
    } catch (NumberFormatException e) {
      System.err.printf(
          "Invalid PORT value \"%s\", using default %d%n", portEnv.trim(), DEFAULT_PORT);
      return DEFAULT_PORT;
    }
  }
}
