package repositorios;

import fuenteProxy.MetaMapa.FuenteMetaMapa;
import fuenteProxy.demo.FuenteDemo;
import java.util.List;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

public class RepositorioFuentes implements WithSimplePersistenceUnit {
  private static RepositorioFuentes instance;

  private RepositorioFuentes(){}

  public static RepositorioFuentes getInstance() {
    if (instance == null) {
      instance = new RepositorioFuentes();
    }
    return instance;
  }

  public void AgregarMetaMapa(FuenteMetaMapa fuente){
    entityManager().persist(fuente);
  }

  public void AgregarDemo(FuenteDemo fuente){
    entityManager().persist(fuente);
  }

  public List<FuenteMetaMapa> getFuentesMetaMapa() {
    return entityManager()
        .createQuery("from FuenteMetaMapa", FuenteMetaMapa.class)
        .getResultList();
  }

  public List<FuenteDemo> getFuentesDemo() {
    return entityManager()
        .createQuery("from FuenteDemo", FuenteDemo.class)
        .getResultList();
  }

}
