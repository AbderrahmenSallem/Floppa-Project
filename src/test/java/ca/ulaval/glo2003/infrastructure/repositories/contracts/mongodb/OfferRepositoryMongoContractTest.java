package ca.ulaval.glo2003.infrastructure.repositories.contracts.mongodb;

import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.contracts.AbstractOfferRepositoryContractTest;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.OfferRepositoryMongo;

import org.junit.jupiter.api.BeforeEach;

public class OfferRepositoryMongoContractTest extends AbstractOfferRepositoryContractTest {

  @BeforeEach
  void resetMongo() {
    MongoRepositoryContractTestSupport.resetDatabase();
  }

  @Override
  protected OfferRepository createRepository() {
    return new OfferRepositoryMongo(MongoRepositoryContractTestSupport.datastore());
  }
}
