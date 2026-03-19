package ca.ulaval.glo2003.infrastructure.repositories.mongodb;

import ca.ulaval.glo2003.entities.Product;
import ca.ulaval.glo2003.entities.ProductCategory;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities.ProductEntity;

import dev.morphia.Datastore;
import dev.morphia.query.filters.Filters;

import java.util.List;

public class ProductRepositoryMongo implements ProductRepository {

    private final Datastore datastore;

    public ProductRepositoryMongo(Datastore datastore) {
        this.datastore = datastore;
    }

    @Override
    public void createProduct(Product product) {
        datastore.save(toEntity(product));
    }

    @Override
    public boolean productExists(String id) {
        return datastore.find(ProductEntity.class)
                .filter(Filters.eq("_id", id))
                .first() != null;
    }

    @Override
    public List<Product> getProducts(String sellerId) {
        return datastore.find(ProductEntity.class)
                .filter(Filters.eq("sellerId", sellerId))
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<Product> getProducts() {
        return datastore.find(ProductEntity.class)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Product getProduct(String id) {
        ProductEntity entity = datastore.find(ProductEntity.class)
                .filter(Filters.eq("_id", id))
                .first();

        return entity == null ? null : toDomain(entity);
    }

    @Override
    public void sellProduct(String id) {
        ProductEntity entity = datastore.find(ProductEntity.class)
                .filter(Filters.eq("_id", id))
                .first();

        if (entity != null) {
            entity = new ProductEntity(
                    entity.getId(),
                    entity.getTitle(),
                    entity.getDescription(),
                    entity.getPrice(),
                    entity.getCategory(),
                    entity.getCreatedAt(),
                    entity.getSellerId(),
                    true
            );

            datastore.save(entity);
        }
    }

    @Override
    public Boolean productAvailableForSale(String productId) {
        ProductEntity entity = datastore.find(ProductEntity.class)
                .filter(Filters.eq("_id", productId))
                .first();

        return entity != null && !entity.getSold();
    }

    private ProductEntity toEntity(Product product) {
        return new ProductEntity(
                product.getId(),
                product.getTitle(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().name(),
                product.getCreatedAt(),
                product.getSellerId(),
                product.isSold()
        );
    }

    private Product toDomain(ProductEntity entity) {
        Product product = new Product(
                entity.getTitle(),
                entity.getDescription(),
                entity.getPrice(),
                ProductCategory.valueOf(entity.getCategory()),
                entity.getId(),
                entity.getSellerId()
        );

        product.setSold(entity.getSold());
        return product;
    }
}