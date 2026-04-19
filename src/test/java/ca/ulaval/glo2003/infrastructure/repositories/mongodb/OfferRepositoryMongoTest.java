package ca.ulaval.glo2003.infrastructure.repositories.mongodb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities.OfferEntity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import dev.morphia.Datastore;
import dev.morphia.query.Query;

@SuppressWarnings("unchecked")
class OfferRepositoryMongoTest {

  private Datastore datastore;
  private OfferRepositoryMongo repository;

  @BeforeEach
  void setUp() {
    datastore = mock(Datastore.class);
    repository = new OfferRepositoryMongo(datastore);
  }

  @Test
  void givenOffer_whenCreatingOffer_thenDatastoreSavesEntity() {
    Offer offer = new Offer("product", "buyer", "msg", 10);

    repository.createOffer(offer);

    verify(datastore).save(any(OfferEntity.class));
  }

  @Test
  void givenExistingOfferInDatastore_whenCheckingOfferExists_thenReturnsTrue() {
    Query<OfferEntity> query = mock(Query.class);

    when(datastore.find(OfferEntity.class)).thenReturn(query);

    when(query.filter(any(dev.morphia.query.filters.Filter[].class))).thenReturn(query);

    when(query.first()).thenReturn(new OfferEntity());

    assertThat(repository.offerFromBuyerForPorductIdExists("b", "p")).isTrue();
  }

  @Test
  void givenOfferEntityInDatastore_whenGettingOffersByProductId_thenReturnsMappedOffers() {
    Query<OfferEntity> query = mock(Query.class);

    OfferEntity entity = new OfferEntity("id", "msg", 10, "p", "b", null, false);

    when(datastore.find(OfferEntity.class)).thenReturn(query);
    when(query.filter(any())).thenReturn(query);
    when(query.stream()).thenReturn(List.of(entity).stream());

    List<Offer> result = repository.getOffersByProductId("p");

    assertThat(result).hasSize(1);
  }

  @Test
  void givenWinnerOfferEntityInDatastore_whenGettingOffersByProductId_thenWinnerFieldIsMapped() {
    Query<OfferEntity> query = mock(Query.class);

    OfferEntity entity = new OfferEntity("id", "msg", 10, "p", "b", null, true);

    when(datastore.find(OfferEntity.class)).thenReturn(query);
    when(query.filter(any())).thenReturn(query);
    when(query.stream()).thenReturn(List.of(entity).stream());

    List<Offer> result = repository.getOffersByProductId("p");

    assertThat(result.get(0).getWinner()).isTrue();
  }

  @Test
  void givenPendingOfferEntityInDatastore_whenGettingOffersByProductId_thenWinnerFieldIsFalse() {
    Query<OfferEntity> query = mock(Query.class);

    OfferEntity entity = new OfferEntity("id", "msg", 10, "p", "b", null, false);

    when(datastore.find(OfferEntity.class)).thenReturn(query);
    when(query.filter(any())).thenReturn(query);
    when(query.stream()).thenReturn(List.of(entity).stream());

    List<Offer> result = repository.getOffersByProductId("p");

    assertThat(result.get(0).getWinner()).isFalse();
  }
}
