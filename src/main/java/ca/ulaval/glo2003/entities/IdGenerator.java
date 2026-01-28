package ca.ulaval.glo2003.entities;

import java.util.UUID;

public class IdGenerator {

  // Generates a unique ID as a string
  public static String generateUniqueId() {
    return UUID.randomUUID().toString();
  }
}
