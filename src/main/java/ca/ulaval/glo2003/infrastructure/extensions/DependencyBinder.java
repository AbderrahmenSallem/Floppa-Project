package ca.ulaval.glo2003.infrastructure.extensions;

import ca.ulaval.glo2003.application.services.*;
import ca.ulaval.glo2003.infrastructure.repositories.*;

import jakarta.inject.Singleton;

import org.glassfish.hk2.utilities.binding.AbstractBinder;

public class DependencyBinder extends AbstractBinder {

  @Override
  protected void configure() {
    bind(SellerService.class).to(ISellerService.class);

    bind(ProductService.class).to(IProductService.class);

    bind(OfferService.class).to(IOfferService.class);

    bind(SellerRepositoryLocal.class).to(ISellerRepository.class).in(Singleton.class);

    bind(ProductRepositoryLocal.class).to(IProductRepository.class).in(Singleton.class);

    bind(OfferRepositoryLocal.class).to(IOfferRepository.class).in(Singleton.class);
  }
}
