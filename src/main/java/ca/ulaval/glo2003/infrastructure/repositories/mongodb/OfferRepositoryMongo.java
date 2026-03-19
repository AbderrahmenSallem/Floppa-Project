package ca.ulaval.glo2003.infrastructure.repositories.mongodb;

import ca.ulaval.glo2003.entities.Offer;
import ca.ulaval.glo2003.infrastructure.repositories.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.entities.OfferEntity;

import dev.morphia.Datastore;
import dev.morphia.query.filters.Filters;

import java.util.List;

public class OfferRepositoryMongo implements OfferRepository {

    private final Datastore datastore;

    public OfferRepositoryMongo(Datastore datastore) {
        this.datastore = datastore;
    }

    @Override
    public void createOffer(Offer offer) {
        datastore.save(toEntity(offer));
    }

    @Override
    public boolean offerFromBuyerForPorductIdExists(String buyer, String productId) {
        return datastore.find(OfferEntity.class)
                .filter(Filters.eq("buyer", buyer),
                        Filters.eq("productId", productId))
                .first() != null;
    }

    @Override
    public List<Offer> getOffersByProductId(String productId) {
        return datastore.find(OfferEntity.class)
                .filter(Filters.eq("productId", productId))
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public void acceptOfferForProduct(String buyer, String productId) {
        List<OfferEntity> entities = datastore.find(OfferEntity.class)
                .filter(Filters.eq("productId", productId))
                .stream()
                .toList();

        for (OfferEntity entity : entities) {
            if (entity.getBuyer().equals(buyer)) {
                entity.setWinner(true);
            }
            datastore.save(entity);
        }
    }

    private OfferEntity toEntity(Offer offer) {
        String id = offer.getBuyer() + "_" + offer.getProductId();

        return new OfferEntity(
                id,
                offer.getMessage(),
                offer.getAmount(),
                offer.getProductId(),
                offer.getBuyer(),
                offer.getCreatedAt(),
                offer.getWinner()
        );
    }

    private Offer toDomain(OfferEntity entity) {
        Offer offer = new Offer(
                entity.getProductId(),
                entity.getBuyer(),
                entity.getMessage(),
                entity.getAmount()
        );

        offer.setWinner(entity.getWinner());
        return offer;
    }
}