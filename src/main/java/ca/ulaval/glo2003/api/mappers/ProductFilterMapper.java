package ca.ulaval.glo2003.api.mappers;

import ca.ulaval.glo2003.api.exceptions.InvalidQueryParameterException;
import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.entities.ProductCategory;

public class ProductFilterMapper {

  public ProductFilterDto fromQueryParams(
      String sellerId, String title, String category, String minPrice, String maxPrice) {
    ProductFilterDto filter = new ProductFilterDto();
    filter.sellerId = normalizeBlank(sellerId);
    filter.title = normalizeBlank(title);
    filter.category = parseCategory(category);
    filter.minPrice = parsePrice(minPrice, "minPrice");
    filter.maxPrice = parsePrice(maxPrice, "maxPrice");
    validatePriceRange(filter.minPrice, filter.maxPrice);
    return filter;
  }

  private ProductCategory parseCategory(String value) {
    if (value == null) {
      return null;
    }
    if (value.isBlank()) {
      throw new InvalidQueryParameterException("category is invalid");
    }
    ProductCategory category = ProductCategory.fromString(value);
    if (category == null) {
      throw new InvalidQueryParameterException("category is invalid");
    }
    return category;
  }

  private Double parsePrice(String value, String parameterName) {
    if (value == null) {
      return null;
    }
    if (!value.matches("^-?\\d+(\\.\\d+)?$")) {
      throw new InvalidQueryParameterException(parameterName + " is invalid");
    }
    double amount = Double.parseDouble(value);
    if (amount < 0) {
      throw new InvalidQueryParameterException(parameterName + " is invalid");
    }
    return amount;
  }

  private void validatePriceRange(Double min, Double max) {
    if (min != null && max != null && min > max) {
      throw new InvalidQueryParameterException("minPrice must be <= maxPrice");
    }
  }

  private String normalizeBlank(String value) {
    if (value == null || value.isBlank()) {
      return null;
    }
    return value;
  }
}
