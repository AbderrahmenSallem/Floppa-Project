package ca.ulaval.glo2003.entities;

public enum ProductCategory {
  ELECTRONICS,
  FOOD,
  CLOTHING,
  BEAUTY,
  SPORTS,
  APPAREL,
  HOUSING;

  public static ProductCategory fromString(String value) {
    if (value == null || value.isBlank()) {
      return null;
    }
    for (ProductCategory category : values()) {
      if (category.name().equalsIgnoreCase(value)) {
        return category;
      }
    }
    return null;
  }
}
