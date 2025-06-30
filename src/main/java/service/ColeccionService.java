package service;

import dominio.Criterio.Criterio;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Hecho;
import repositorios.RepositorioColecciones;
import java.util.List;
import java.util.stream.Collectors;

public class ColeccionService {
  RepositorioColecciones repositorioColecciones;
  SolicitudService solicitudService;

  public ColeccionService(RepositorioColecciones repositrioColecciones, SolicitudService solicitudService) {
    this.repositorioColecciones = repositrioColecciones;
    this.solicitudService = solicitudService;
  }

  public void crearColeccion(Coleccion nuevaColeccion){
    repositorioColecciones.agregar(nuevaColeccion);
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
