import consenso.Consensuador;
import consenso.FiltroConsenso;
import dominio.Informacion.Fuente;
import java.util.List;
import repositorios.RepositorioConsensuados;
import repositorios.RepositorioFuente;

public class MainHechoConsensuado {

  public static void main(String[] args) {
      RepositorioFuente repositorioFuente = RepositorioFuente.getInstance();
      RepositorioConsensuados repositorioFiltroConsenso = RepositorioConsensuados.getInstance();

    System.out.println("Iniciando proceso de consenso global... (" + new java.util.Date() + ")");


    List<Fuente> todasLasFuentes = repositorioFuente.getAllFuentes();
    List<FiltroConsenso> todosLosAlgoritmos = repositorioFiltroConsenso.findAll();


    Consensuador consensuador = new Consensuador(todosLosAlgoritmos);

    consensuador.actualizarHechosConsensuados(todasLasFuentes);

    System.out.println("Proceso de consenso global finalizado.");
  }
}
