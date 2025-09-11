package MainEjecutables;

import consenso.AlgoritmoConsenso;
import consenso.Consensuador;
import consenso.consensos.Absoluta;
import consenso.consensos.MayoriaSimple;
import consenso.consensos.MultiplesMenciones;
import java.util.List;
import repositorios.RepositorioConsensuados;
import repositorios.RepositorioFuentes;

public class MainConseso {
  public static void main(String[] args) {
    RepositorioFuentes repoFuentes = RepositorioFuentes.getInstance();
    List<AlgoritmoConsenso> algoritmos = List.of(new Absoluta(), new MayoriaSimple(), new MultiplesMenciones());
    Consensuador consensuador = new Consensuador(algoritmos, new RepositorioConsensuados());
    consensuador.actualizarHechosConsensuados(repoFuentes.getFuentes());
  }
}
