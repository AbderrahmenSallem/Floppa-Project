package ca.ulaval.glo2003.infrastructure.extensions;

import ca.ulaval.glo2003.infrastructure.repositories.IProductRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ISellerRepository;
import ca.ulaval.glo2003.infrastructure.repositories.ProductRepositoryLocal;
import ca.ulaval.glo2003.infrastructure.repositories.SellerRepositoryLocal;
import ca.ulaval.glo2003.application.services.IProductService;
import ca.ulaval.glo2003.application.services.ISellerService;
import ca.ulaval.glo2003.application.services.ProductService;
import ca.ulaval.glo2003.application.services.SellerService;

import jakarta.inject.Singleton;

import org.glassfish.hk2.utilities.binding.AbstractBinder;

public class DependencyBinder extends AbstractBinder {

  @Override
  protected void configure() {
    bind(SellerService.class).to(ISellerService.class);

    bind(ProductService.class).to(IProductService.class);

    bind(SellerRepositoryLocal.class).to(ISellerRepository.class).in(Singleton.class);

    bind(ProductRepositoryLocal.class).to(IProductRepository.class).in(Singleton.class);
  }
}
