package ca.ulaval.glo2003.infrastructure.repositories.mongodb;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities.ProductEntity;

import dev.morphia.Datastore;
import dev.morphia.query.Query;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductRepositoryMongoTest {

    private Datastore datastore;
    private ProductRepositoryMongo repository;

    @BeforeEach
    void setUp() {
        datastore = mock(Datastore.class);
        repository = new ProductRepositoryMongo(datastore);
    }

    @Test
    void givenProduct_whenCreatingProduct_thenDatastoreSavesEntity() {
        Product product = new Product("t","d",10.0, ProductCategory.FOOD,"id","seller");

        repository.createProduct(product);

        verify(datastore).save(any(ProductEntity.class));
    }

    @Test
    void givenExistingProductInDatastore_whenCheckingProductExists_thenReturnsTrue() {
        Query<ProductEntity> query = mock(Query.class);

        when(datastore.find(ProductEntity.class)).thenReturn(query);
        when(query.filter(any())).thenReturn(query);
        when(query.first()).thenReturn(new ProductEntity());

        assertThat(repository.productExists("id")).isTrue();
    }

    @Test
    void givenProductInDatastore_whenGettingProduct_thenReturnsMappedProduct() {
        Query<ProductEntity> query = mock(Query.class);

        ProductEntity entity = new ProductEntity("id","t","d",10.0,"FOOD",null,"seller",false);

        when(datastore.find(ProductEntity.class)).thenReturn(query);
        when(query.filter(any())).thenReturn(query);
        when(query.first()).thenReturn(entity);

        Product result = repository.getProduct("id");

        assertThat(result.getId()).isEqualTo("id");
    }

    @Test
    void givenSoldProductInDatastore_whenCheckingProductAvailableForSale_thenReturnsFalse() {
        Query<ProductEntity> query = mock(Query.class);

        ProductEntity entity = new ProductEntity("id","t","d",10.0,"BOOK",null,"seller",true);

        when(datastore.find(ProductEntity.class)).thenReturn(query);
        when(query.filter(any())).thenReturn(query);
        when(query.first()).thenReturn(entity);

        assertThat(repository.productAvailableForSale("id")).isFalse();
    }
}