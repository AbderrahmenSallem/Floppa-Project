package ca.ulaval.glo2003.api.responses;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.application.dtos.ProductSummaryDto;
import ca.ulaval.glo2003.entities.ProductCategory;

import org.junit.jupiter.api.Test;

class ProductWithDetailsResponseTest {

  @Test
  void givenUnsoldProductSummary_whenBuildingResponse_thenSaleStatusIsOngoing() {
    ProductSummaryDto dto = new ProductSummaryDto();
    dto.id = "p1";
    dto.createdAt = "2020-06-30T23:54:23.382Z";
    dto.title = "Nice hairbrush";
    dto.description = "Pink and all.";
    dto.suggestedPrice = 34.21;
    dto.category = ProductCategory.BEAUTY;
    dto.sold = false;

    ProductWithDetailsResponse response = ProductWithDetailsResponse.from(dto);

    assertThat(response.saleStatus).isEqualTo("ongoing");
  }

  @Test
  void givenSoldProductSummary_whenBuildingResponse_thenSaleStatusIsSold() {
    ProductSummaryDto dto = new ProductSummaryDto();
    dto.id = "p1";
    dto.createdAt = "2020-06-30T23:54:23.382Z";
    dto.title = "Nice hairbrush";
    dto.description = "Pink and all.";
    dto.suggestedPrice = 34.21;
    dto.category = ProductCategory.BEAUTY;
    dto.sold = true;

    ProductWithDetailsResponse response = ProductWithDetailsResponse.from(dto);

    assertThat(response.saleStatus).isEqualTo("sold");
  }
}
