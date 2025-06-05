package agregador.service;

import agregador.dominio.Criterio.Criterio;
import agregador.dominio.Informacion.Coleccion;
import agregador.dominio.Informacion.Hecho;
import agregador.dominio.Solicitud.SolicitudEliminacion;
import agregador.repositorio.RepositorioSolicitudes;
import agregador.repositorio.RepositrioColecciones;
import java.util.List;
import java.util.stream.Collectors;

public class ColeccionService {
  RepositrioColecciones repositrioColecciones;
  SolicitudService solicitudService;

  public ColeccionService(RepositrioColecciones repositrioColecciones, SolicitudService solicitudService) {
    this.repositrioColecciones = repositrioColecciones;
    this.solicitudService = solicitudService;
  }

  public void crearColeccion(Coleccion nuevaColeccion){
    repositrioColecciones.agregar(nuevaColeccion);
  }

  public List<Hecho> navegarColeccion(Coleccion coleccionANavegar){
    return coleccionANavegar.obtenerHechos(this.solicitudService.obtenerTitulosBloqueados());
  }

  public List<Hecho> navegarColeccionConFiltro(Coleccion coleccionANavegar,List<Criterio> filtros){
    return coleccionANavegar.obtenerHechos(this.solicitudService.obtenerTitulosBloqueados()).stream()
        .filter(h-> filtros.stream().allMatch(f-> f.aplica(h)))
        .collect(Collectors.toList());
  }


}
