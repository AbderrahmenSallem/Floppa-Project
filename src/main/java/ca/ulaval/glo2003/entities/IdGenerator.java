package ca.ulaval.glo2003.entities;

import java.util.UUID;

public class IdGenerator {

  public static String generateGuid() {
    return UUID.randomUUID().toString();
  }
}
