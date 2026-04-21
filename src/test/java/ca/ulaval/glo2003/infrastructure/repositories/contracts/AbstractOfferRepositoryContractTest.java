package ca.ulaval.glo2003.infrastructure.repositories.contracts;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.entities.OfferRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public abstract class AbstractOfferRepositoryContractTest {

  private OfferRepository repository;

  protected abstract OfferRepository createRepository();

  @BeforeEach
  void setUpContract() {
    repository = createRepository();
  }

  @Test
  void givenTwoOffersForSameProduct_whenAcceptingOne_thenOnlyAcceptedOfferIsWinner() {
    Offer selectedOffer =
        new Offer(
            "product-id-1",
            "buyer-1",
            "I can pay this amount today and pick up the product right away in person.",
            200.0);
    Offer otherOffer =
        new Offer(
            "product-id-1",
            "buyer-2",
            "I can pay this amount today and pick up the product right away in person.",
            210.0);

    repository.createOffer(selectedOffer);
    repository.createOffer(otherOffer);
    repository.acceptOfferForProduct("buyer-1", "product-id-1");

    assertThat(repository.offerFromBuyerForProductIdExists("buyer-1", "product-id-1")).isTrue();
    assertThat(repository.offerFromBuyerForProductIdExists("buyer-2", "product-id-1")).isTrue();

    Offer winner =
        repository.getOffersByProductId("product-id-1").stream()
            .filter(offer -> offer.getBuyer().equals("buyer-1"))
            .findFirst()
            .orElseThrow();
    Offer loser =
        repository.getOffersByProductId("product-id-1").stream()
            .filter(offer -> offer.getBuyer().equals("buyer-2"))
            .findFirst()
            .orElseThrow();

    assertThat(winner.getWinner()).isTrue();
    assertThat(loser.getWinner()).isFalse();
  }
}
