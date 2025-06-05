package agregador.service;

import agregador.dominio.Solicitud.DetectorDeSpam;
//import agregador.dominio.Informacion.FuenteDinamica;
import agregador.dominio.Solicitud.SolicitudEliminacion;
import agregador.repositorio.RepositorioSolicitudes;
import java.util.List;
import java.util.stream.Collectors;

public class SolicitudService {
  RepositorioSolicitudes repositorioSolicitudes;
  DetectorDeSpam detectorDeSpam;


  public SolicitudService(RepositorioSolicitudes repositorioSolicitudes,
                          DetectorDeSpam detectorDeSpam) {
    this.repositorioSolicitudes = repositorioSolicitudes;
    this.detectorDeSpam = detectorDeSpam;
  }


  public void crearSolicitudEliminacion(SolicitudEliminacion nuevaSolicitud){
    repositorioSolicitudes.agregar(nuevaSolicitud);
  }

  public void aceptarSolicitudEliminacion(SolicitudEliminacion solicitud){
    solicitud.aceptar();
  }

  public List<String> obtenerTitulosBloqueados() {
    return repositorioSolicitudes.getSolicitudes().stream()
        .filter(SolicitudEliminacion::estaAceptada)
        .map(SolicitudEliminacion::getTituloHecho)
        .collect(Collectors.toList());
  }


  public void negarSolicitudEliminacion(SolicitudEliminacion solicitud){
    solicitud.rechazar();
  }

  /*
  public void crearHechoDinamico(Hecho hechoNuevo){
    fuenteDinamica.agregar(hechoNuevo);
  }
*/

  public void eliminarSpam(SolicitudEliminacion solicitud){
    if(detectorDeSpam.esSpam(solicitud.getMotivo())) {
      solicitud.rechazar();
    }
  }
}

