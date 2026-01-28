package ca.ulaval.glo2003.application.extensions;

import ca.ulaval.glo2003.application.repositories.ISellerRepository;
import ca.ulaval.glo2003.application.repositories.SellerRepositoryLocal;
import ca.ulaval.glo2003.application.services.ISellerService;
import ca.ulaval.glo2003.application.services.SellerService;

import jakarta.inject.Singleton;

import org.glassfish.hk2.utilities.binding.AbstractBinder;

public class DependencyBinder extends AbstractBinder {

  @Override
  protected void configure() {

    bind(SellerService.class).to(ISellerService.class);

    bind(SellerRepositoryLocal.class).to(ISellerRepository.class).in(Singleton.class);
  }
}
