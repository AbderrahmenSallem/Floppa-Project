package ca.ulaval.glo2003.infrastructure.repositories.contracts.inmemory;

import ca.ulaval.glo2003.entities.OfferRepository;
import ca.ulaval.glo2003.infrastructure.repositories.contracts.AbstractOfferRepositoryContractTest;
import ca.ulaval.glo2003.infrastructure.repositories.inmemory.OfferRepositoryLocal;

public class OfferRepositoryLocalContractTest extends AbstractOfferRepositoryContractTest {

  @Override
  protected OfferRepository createRepository() {
    return new OfferRepositoryLocal();
  }
}
