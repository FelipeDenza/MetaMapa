package repositorios;

import agregador.AgregadorF;
import dominio.Informacion.Fuente;
import fuenteDinamica.FuenteDinamica;
import fuenteEstatica.FuenteEstatica;
import fuenteProxy.MetaMapa.FuenteMetaMapa;
import fuenteProxy.demo.FuenteDemo;
import java.util.ArrayList;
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


  public void agregar(Fuente fuente) {
    entityManager().persist(fuente);
  }

  public List<Fuente> getAllFuentes() {
    return entityManager()
        .createQuery("from Fuente", Fuente.class) // Simplemente consulta la clase base
        .getResultList();
  }


  public void AgregarMetaMapa(FuenteMetaMapa fuente){
    entityManager().persist(fuente);
  }

  public void AgregarDemo(FuenteDemo fuente){
    entityManager().persist(fuente);
  }

  public void AgregarDinamica(FuenteDinamica fuente){
    entityManager().persist(fuente);
  }

  public void AgregarEstatica(FuenteEstatica fuente){
    entityManager().persist(fuente);
  }

  public void AgregarAgregador(AgregadorF fuente){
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

  public List<FuenteDinamica> getFuentesDinamicas() {
    return entityManager()
        .createQuery("from FuenteDinamica", FuenteDinamica.class)
        .getResultList();
  }

  public List<FuenteEstatica> getFuentesEstaticas() {
    return entityManager()
        .createQuery("from FuenteEstatica", FuenteEstatica.class)
        .getResultList();
  }

  public List<AgregadorF> getFuentesAgregador() {
    return entityManager()
        .createQuery("from AgregadorF", AgregadorF.class)
        .getResultList();
  }

//  public List<Fuente> getFuentes() {
//    List<Fuente> fuentes = new ArrayList<>();
//    fuentes.addAll(getFuentesMetaMapa());
//    fuentes.addAll(getFuentesDemo());
//    fuentes.addAll(getFuentesDinamicas());
//    fuentes.addAll(getFuentesEstaticas());
//    fuentes.addAll(getFuentesAgregador());
//    return fuentes;
//  }


}
