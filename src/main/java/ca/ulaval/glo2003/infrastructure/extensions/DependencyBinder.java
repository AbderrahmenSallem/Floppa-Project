package ca.ulaval.glo2003.infrastructure.extensions;

import ca.ulaval.glo2003.application.services.OfferServiceImpl;
import ca.ulaval.glo2003.application.services.ProductServiceImpl;
import ca.ulaval.glo2003.application.services.SellerServiceImpl;
import ca.ulaval.glo2003.infrastructure.repositories.*;

import jakarta.inject.Singleton;

import org.glassfish.hk2.utilities.binding.AbstractBinder;

public class DependencyBinder extends AbstractBinder {

  @Override
  protected void configure() {
    bindAsContract(SellerServiceImpl.class).in(Singleton.class);
    bindAsContract(ProductServiceImpl.class).in(Singleton.class);
    bindAsContract(OfferServiceImpl.class).in(Singleton.class);

    bind(SellerRepositoryLocal.class).to(SellerRepository.class).in(Singleton.class);
    bind(ProductRepositoryLocal.class).to(ProductRepository.class).in(Singleton.class);
    bind(OfferRepositoryLocal.class).to(OfferRepository.class).in(Singleton.class);
  }
}
