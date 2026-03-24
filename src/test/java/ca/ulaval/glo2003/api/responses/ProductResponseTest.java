package ca.ulaval.glo2003.api.responses;

import static com.google.common.truth.Truth.assertThat;

import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;

import org.junit.jupiter.api.Test;

import java.util.List;

class ProductResponseTest {

  @Test
  void givenUnsoldProduct_whenBuildingProductResponse_thenSelectedOfferIsNull() {
    Product product =
        new Product(
            "Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, "product-1", "123");

    Offer offer =
        new Offer(
            "product-1",
            "johnny123",
            "Thank you for your product listing and I can pay and pick up this week for sure.",
            54.24);

    ProductResponse response = ProductResponse.from(product, List.of(offer));

    assertThat(response.selectedOffer).isNull();
    assertThat(response.saleStatus).isEqualTo("ongoing");
  }

  @Test
  void givenSoldProductWithWinningOffer_whenBuildingProductResponse_thenSelectedOfferIsMapped() {
    Product product =
        new Product(
            "Nice hairbrush", "Pink and all.", 34.21, ProductCategory.BEAUTY, "product-1", "123");
    product.setSold(true);

    Offer losingOffer =
        new Offer(
            "product-1",
            "johnny123",
            "Thank you for your product listing and I can pay and pick up this week for sure.",
            54.22);
    Offer winningOffer =
        new Offer(
            "product-1",
            "sammy456",
            "I like your product and I can transfer the money today and pick up immediately.",
            54.24);
    winningOffer.setWinner(true);

    ProductResponse response = ProductResponse.from(product, List.of(losingOffer, winningOffer));

    assertThat(response.selectedOffer).isNotNull();
    assertThat(response.selectedOffer.username).isEqualTo("sammy456");
    assertThat(response.selectedOffer.amount).isEqualTo(54.24);
    assertThat(response.saleStatus).isEqualTo("sold");
  }
}
