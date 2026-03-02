package ca.ulaval.glo2003.infrastructure.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import ca.ulaval.glo2003.entities.Offer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class OfferRepositoryLocalTest {

  private OfferRepositoryLocal repository;

  @BeforeEach
  void setUp() {
    repository = new OfferRepositoryLocal();
  }

  @Test
  void givenOffersForProduct_whenGettingOffersByProductId_thenReturnMatchingOffers() {
    Offer offer1 = new Offer("product-1", "buyer-1", "message-1", 10.0);
    Offer offer2 = new Offer("product-1", "buyer-2", "message-2", 20.0);
    Offer offer3 = new Offer("product-2", "buyer-1", "message-3", 30.0);

    repository.createOffer(offer1);
    repository.createOffer(offer2);
    repository.createOffer(offer3);

    List<Offer> result = repository.getOffersForProductId("product-1");

    assertThat(result).containsExactlyInAnyOrder(offer1, offer2);
  }

  @Test
  void givenNoOffersForProduct_whenGettingOffersByProductId_thenReturnEmptyList() {
    Offer offer1 = new Offer("product-1", "buyer-1", "message-1", 10.0);
    repository.createOffer(offer1);

    List<Offer> result = repository.getOffersForProductId("product-2");

    assertThat(result).isEmpty();
  }
}
