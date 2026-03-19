package ca.ulaval.glo2003.infrastructure.repositories.mongodb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities.SellerEntity;

import dev.morphia.Datastore;
import dev.morphia.query.Query;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SellerRepositoryMongoTest {

    private Datastore datastore;
    private SellerRepositoryMongo repository;

    @BeforeEach
    void setUp() {
        datastore = mock(Datastore.class);
        repository = new SellerRepositoryMongo(datastore);
    }

    @Test
    void givenSeller_whenCreatingSeller_thenDatastoreSavesEntity() {
        Seller seller = new Seller("A","B","C","D","E","id","date");

        repository.createSeller(seller);

        verify(datastore).save(any(SellerEntity.class));
    }

    @Test
    void givenExistingSellerInDatastore_whenCheckingSellerExists_thenReturnsTrue() {
        Query<SellerEntity> query = mock(Query.class);

        when(datastore.find(SellerEntity.class)).thenReturn(query);
        when(query.filter(any())).thenReturn(query);
        when(query.first()).thenReturn(new SellerEntity());

        boolean result = repository.sellerExists("id");

        assertThat(result).isTrue();
    }

    @Test
    void givenNoSellerInDatastore_whenCheckingSellerExists_thenReturnsFalse() {
        Query<SellerEntity> query = mock(Query.class);

        when(datastore.find(SellerEntity.class)).thenReturn(query);
        when(query.filter(any())).thenReturn(query);
        when(query.first()).thenReturn(null);

        assertThat(repository.sellerExists("id")).isFalse();
    }

    @Test
    void givenSellerInDatastore_whenGettingSellerById_thenReturnsMappedSeller() {
        Query<SellerEntity> query = mock(Query.class);

        SellerEntity entity = new SellerEntity("A","B","C","D","E","id","date");

        when(datastore.find(SellerEntity.class)).thenReturn(query);
        when(query.filter(any())).thenReturn(query);
        when(query.first()).thenReturn(entity);

        Seller result = repository.getSellerById("id");

        assertThat(result.getId()).isEqualTo("id");
    }

    @Test
    void givenNoSellerInDatastore_whenGettingSellerById_thenReturnsNull() {
        Query<SellerEntity> query = mock(Query.class);

        when(datastore.find(SellerEntity.class)).thenReturn(query);
        when(query.filter(any())).thenReturn(query);
        when(query.first()).thenReturn(null);

        assertThat(repository.getSellerById("id")).isNull();
    }
}