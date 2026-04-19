package ca.ulaval.glo2003.infrastructure.repositories.contracts.inmemory;

import ca.ulaval.glo2003.entities.ProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.contracts.AbstractProductRepositoryContractTest;
import ca.ulaval.glo2003.infrastructure.repositories.inmemory.ProductRepositoryLocal;

public class ProductRepositoryLocalContractTest extends AbstractProductRepositoryContractTest {

  @Override
  protected ProductRepository createRepository() {
    return new ProductRepositoryLocal();
  }
}
