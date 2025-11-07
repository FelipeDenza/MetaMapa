package consenso.consensos;

import consenso.FiltroConsenso;
import consenso.RegistroHechoConsenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;
import javax.persistence.Entity;
import repositorios.RepositorioConsensuados;
import static consenso.consensos.TipoConsenso.MAYORIA_SIMPLE;

public class MayoriaSimple extends FiltroConsenso {

  public String getNombre() {
    return ("MayoriaSimple");
  }

  @Override
  public boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales) {
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();

    return cantidadSeRepiteElMismoHecho >= fuentesTotales/2;
  }

  @Override
  public List<Hecho> devolverHechosConsensuados(Fuente fuente, RepositorioConsensuados repo) {
    return repo.getHechosConsensuados(fuente, MAYORIA_SIMPLE);
  }
}
