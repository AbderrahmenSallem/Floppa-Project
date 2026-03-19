package ca.ulaval.glo2003.infrastructure.repositories.mongodb;

import ca.ulaval.glo2003.entities.Seller;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepository;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities.SellerEntity;

import dev.morphia.Datastore;
import dev.morphia.query.filters.Filters;

public class SellerRepositoryMongo implements SellerRepository {

    private final Datastore datastore;

    public SellerRepositoryMongo(Datastore datastore) {
        this.datastore = datastore;
    }

    @Override
    public void createSeller(Seller seller) {
        SellerEntity entity = toEntity(seller);
        datastore.save(entity);
    }

    @Override
    public boolean sellerExists(String sellerId) {
        return datastore.find(SellerEntity.class)
                .filter(Filters.eq("_id", sellerId))
                .first() != null;
    }

    @Override
    public Seller getSellerById(String sellerId) {
        SellerEntity entity = datastore.find(SellerEntity.class)
                .filter(Filters.eq("_id", sellerId))
                .first();

        if (entity == null) {
            return null;
        }

        return toDomain(entity);
    }

    private SellerEntity toEntity(Seller seller) {
        return new SellerEntity(
                seller.getName(),
                seller.getBirthdate(),
                seller.getEmail(),
                seller.getPhoneNumber(),
                seller.getBio(),
                seller.getId(),
                seller.getCreationDate()
        );
    }

    private Seller toDomain(SellerEntity entity) {
        return new Seller(
                entity.getName(),
                entity.getBirthdate(),
                entity.getEmail(),
                entity.getPhoneNumber(),
                entity.getBio(),
                entity.getId(),
                entity.getCreationDate()
        );
    }
}