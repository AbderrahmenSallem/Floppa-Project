package ca.ulaval.glo2003.application.filters;

import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.entities.Product;

public class ProductFilter {

  public static boolean matches(Product product, ProductFilterDto filter) {
    return matchesSeller(product, filter)
        && matchesTitle(product, filter)
        && matchesCategory(product, filter)
        && matchesMinPrice(product, filter)
        && matchesMaxPrice(product, filter);
  }

  private static boolean matchesSeller(Product product, ProductFilterDto filter) {
    if (filter.sellerId == null || filter.sellerId.isBlank()) return true;
    return product.getSellerId().equals(filter.sellerId);
  }

  private static boolean matchesTitle(Product product, ProductFilterDto filter) {
    if (filter.title == null || filter.title.isBlank()) return true;
    return product.getTitle().toLowerCase().contains(filter.title.toLowerCase());
  }

  private static boolean matchesCategory(Product product, ProductFilterDto filter) {
    if (filter.category == null) return true;
    return product.getCategory().equals(filter.category);
  }

  private static boolean matchesMinPrice(Product product, ProductFilterDto filter) {
    if (filter.minPrice == null) return true;
    return product.getPrice() >= filter.minPrice;
  }

  private static boolean matchesMaxPrice(Product product, ProductFilterDto filter) {
    if (filter.maxPrice == null) return true;
    return product.getPrice() <= filter.maxPrice;
  }
}
