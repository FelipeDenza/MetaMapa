package repositorios;

import dominio.Informacion.Fuente;
import fuenteProxy.MetaMapa.FuenteMetaMapa;
import fuenteProxy.demo.FuenteDemo;
import java.util.List;
import java.util.ArrayList;

public class RepositorioFuentes {
  private static RepositorioFuentes instance;
  private List<FuenteMetaMapa> repoMetaMapa = new ArrayList<>();
  private List<FuenteDemo> repoDemo = new ArrayList<>();
  private List<Fuente> fuentes = new ArrayList<>();

  private RepositorioFuentes(){}

  public static RepositorioFuentes getInstance() {
    if (instance == null) {
      instance = new RepositorioFuentes();
    }
    return instance;
  }

  public void AgregarMetaMapa(FuenteMetaMapa fuente){
    repoMetaMapa.add(fuente);
  }

  public void AgregarDemo(FuenteDemo fuente){
    repoDemo.add(fuente);
  }

  public void AgregarFuente(Fuente fuente){
    fuentes.add(fuente);
  }

  public List<FuenteMetaMapa> getRepoMetaMapa() {
    return repoMetaMapa;
  }

  public List<FuenteDemo> getRepoDemo() {
    return repoDemo;
  }

  public List<Fuente> getFuentes() {
    return fuentes;
  }


}
