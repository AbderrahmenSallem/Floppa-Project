package ca.ulaval.glo2003.infrastructure.extensions;

import ca.ulaval.glo2003.application.services.*;
import ca.ulaval.glo2003.application.validators.FavoriteValidator;
import ca.ulaval.glo2003.application.validators.OfferValidator;
import ca.ulaval.glo2003.application.validators.ProductValidator;
import ca.ulaval.glo2003.application.validators.SellerValidator;
import ca.ulaval.glo2003.entities.FavoriteRepository;
import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.entities.SellerRepository;
import ca.ulaval.glo2003.infrastructure.repositories.inmemory.*;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.*;

import jakarta.inject.Singleton;

import org.glassfish.hk2.utilities.binding.AbstractBinder;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import dev.morphia.Datastore;
import dev.morphia.Morphia;

public class DependencyBinder extends AbstractBinder {

  private static final String PERSISTENCE_MONGO = "mongo";
  private static final String PERSISTENCE_INMEMORY = "inmemory";

  @Override
  @SuppressWarnings("removal")
  protected void configure() {

    // validators
    bindAsContract(SellerValidator.class).in(Singleton.class);
    bindAsContract(ProductValidator.class).in(Singleton.class);
    bindAsContract(OfferValidator.class).in(Singleton.class);
    bindAsContract(FavoriteValidator.class).in(Singleton.class);

    // services
    bindAsContract(SellerServiceImpl.class).in(Singleton.class);
    bindAsContract(ProductServiceImpl.class).in(Singleton.class);
    bindAsContract(OfferServiceImpl.class).in(Singleton.class);
    bindAsContract(FavoriteServiceImpl.class).in(Singleton.class);

    // repositories
    String persistence = System.getProperty("persistence", PERSISTENCE_INMEMORY);
    if (persistence.equalsIgnoreCase(PERSISTENCE_MONGO)) {

      String mongoUrl = System.getenv("MONGO_CLUSTER_URL");
      String mongoDb = System.getenv("MONGO_DATABASE");

      if (mongoUrl == null || mongoDb == null) {
        throw new RuntimeException("Missing MongoDB environment variables");
      }

      MongoClient client = MongoClients.create(mongoUrl);
      Datastore datastore = Morphia.createDatastore(client, mongoDb);

      bind(new SellerRepositoryMongo(datastore)).to(SellerRepository.class);

      bind(new ProductRepositoryMongo(datastore)).to(ProductRepository.class);

      bind(new OfferRepositoryMongo(datastore)).to(OfferRepository.class);

      bind(FavoriteRepositoryLocal.class).to(FavoriteRepository.class).in(Singleton.class);

    } else {
      bind(SellerRepositoryLocal.class).to(SellerRepository.class).in(Singleton.class);
      bind(ProductRepositoryLocal.class).to(ProductRepository.class).in(Singleton.class);
      bind(OfferRepositoryLocal.class).to(OfferRepository.class).in(Singleton.class);
      bind(FavoriteRepositoryLocal.class).to(FavoriteRepository.class).in(Singleton.class);
    }
  }
}
