package MainEjecutables;

import fuenteProxy.demo.FuenteDemo;
import java.util.List;
import repositorios.RepositorioFuente;
import repositorios.RepositorioFuentes;

public class MainRepositorioFDemo {
  public static void main(String[] args) {
    List<FuenteDemo> fuentesDemo = RepositorioFuente.getInstance().getAllFuentesDemo();

    for (FuenteDemo demo : fuentesDemo) {
      System.out.println("Actualizando fuente: " + demo.getNombre());
      demo.actualizarHechos();
    }
  }
}
