package consenso.consensos;

import consenso.FiltroConsenso;
import consenso.RegistroHechoConsenso;
import consenso.AlgoritmoConsenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;
import repositorios.RepositorioConsensuados;
import static consenso.consensos.TipoConsenso.ABSOLUTO;

public class Absoluta implements AlgoritmoConsenso, FiltroConsenso {

  @Override
  public boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales) {
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();

    return cantidadSeRepiteElMismoHecho == fuentesTotales;
  }

  @Override
  public List<Hecho> devolverHechosConsensuados(Fuente fuente, RepositorioConsensuados repo) {
    return repo.getHechosConsensuados(fuente, ABSOLUTO);
  }

}
