package ca.ulaval.glo2003.infrastructure.repositories.contracts.inmemory;

import ca.ulaval.glo2003.entities.SellerRepository;
import ca.ulaval.glo2003.infrastructure.repositories.contracts.AbstractSellerRepositoryContractTest;
import ca.ulaval.glo2003.infrastructure.repositories.inmemory.SellerRepositoryLocal;

public class SellerRepositoryLocalContractTest extends AbstractSellerRepositoryContractTest {

  @Override
  protected SellerRepository createRepository() {
    return new SellerRepositoryLocal();
  }
}
