package ca.ulaval.glo2003.infrastructure.repositories.contracts.mongodb;

import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.contracts.AbstractProductRepositoryContractTest;
import ca.ulaval.glo2003.infrastructure.repositories.mongodb.ProductRepositoryMongo;

import org.junit.jupiter.api.BeforeEach;

public class ProductRepositoryMongoContractTest extends AbstractProductRepositoryContractTest {

  @BeforeEach
  void resetMongo() {
    MongoRepositoryContractTestSupport.resetDatabase();
  }

  @Override
  protected ProductRepository createRepository() {
    return new ProductRepositoryMongo(MongoRepositoryContractTestSupport.datastore());
  }
}
