package consenso.consensos;

import consenso.FiltroConsenso;
import consenso.RegistroHechoConsenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;
import javax.persistence.Entity;
import repositorios.RepositorioConsensuados;

public class MultiplesMenciones extends FiltroConsenso {

  public String getNombre() {
    return ("MultiplesElecciones");
  }

  @Override
  public boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales) {
    int cantidadSeRepiteElMismoHecho = registro.cantidadHechosIguales();
    boolean hayMismoTituloEnOtraFuente = listaRegistros.stream().anyMatch(otroReg -> otroReg.tieneFuenteDistintaA(registro.getFuentes()));

    return cantidadSeRepiteElMismoHecho >= 2
        && !hayMismoTituloEnOtraFuente;
  }

  @Override
  public List<Hecho> devolverHechosConsensuados(Fuente fuente, RepositorioConsensuados repo) {
    return repo.getHechosConsensuados(fuente, TipoConsenso.MULTIPLES_MENCIONES);
  }

}
