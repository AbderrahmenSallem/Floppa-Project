package ca.ulaval.glo2003.infrastructure.repositories.contracts.mongodb;

import ca.ulaval.glo2003.entities.SellerRepository;
import ca.ulaval.glo2003.infrastructure.repositories.contracts.AbstractSellerRepositoryContractTest;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.SellerRepositoryMongo;

import org.junit.jupiter.api.BeforeEach;

public class SellerRepositoryMongoContractTest extends AbstractSellerRepositoryContractTest {

  @BeforeEach
  void resetMongo() {
    MongoRepositoryContractTestSupport.resetDatabase();
  }

  @Override
  protected SellerRepository createRepository() {
    return new SellerRepositoryMongo(MongoRepositoryContractTestSupport.datastore());
  }
}
