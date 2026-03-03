package ca.ulaval.glo2003.api.mappers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import ca.ulaval.glo2003.api.exceptions.InvalidQueryParameterException;
import ca.ulaval.glo2003.application.dtos.ProductFilterDto;
import ca.ulaval.glo2003.entities.ProductCategory;

import org.junit.jupiter.api.Test;

public class ProductFilterMapperTest {

  private final ProductFilterMapper mapper = new ProductFilterMapper();

  @Test
  void givenValidParams_whenMapping_thenBuildsFilter() {
    ProductFilterDto filter = mapper.fromQueryParams("seller-1", "Brush", "beauty", "10.5", "20");

    assertThat(filter.sellerId).isEqualTo("seller-1");
    assertThat(filter.title).isEqualTo("Brush");
    assertThat(filter.category).isEqualTo(ProductCategory.BEAUTY);
    assertThat(filter.minPrice).isEqualTo(10.5);
    assertThat(filter.maxPrice).isEqualTo(20.0);
  }

  @Test
  void givenBlankSellerAndTitle_whenMapping_thenNormalizesToNull() {
    ProductFilterDto filter = mapper.fromQueryParams("  ", "", null, null, null);

    assertThat(filter.sellerId).isNull();
    assertThat(filter.title).isNull();
  }

  @Test
  void givenInvalidCategory_whenMapping_thenThrows() {
    assertThatThrownBy(() -> mapper.fromQueryParams(null, null, "not-a-category", null, null))
        .isInstanceOf(InvalidQueryParameterException.class)
        .hasMessage("category is invalid");
  }

  @Test
  void givenInvalidMinPrice_whenMapping_thenThrows() {
    assertThatThrownBy(() -> mapper.fromQueryParams(null, null, null, "abc", null))
        .isInstanceOf(InvalidQueryParameterException.class)
        .hasMessage("minPrice is invalid");
  }

  @Test
  void givenNegativeMaxPrice_whenMapping_thenThrows() {
    assertThatThrownBy(() -> mapper.fromQueryParams(null, null, null, null, "-1"))
        .isInstanceOf(InvalidQueryParameterException.class)
        .hasMessage("maxPrice is invalid");
  }

  @Test
  void givenMinGreaterThanMax_whenMapping_thenThrows() {
    assertThatThrownBy(() -> mapper.fromQueryParams(null, null, null, "10", "5"))
        .isInstanceOf(InvalidQueryParameterException.class)
        .hasMessage("minPrice must be <= maxPrice");
  }
}
