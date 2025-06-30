package service;

import dominio.Solicitud.DetectorDeSpam;
//import agregador.dominio.Informacion.FuenteDinamica;
import dominio.Solicitud.SolicitudEliminacion;
import repositorios.RepositorioSolicitudes;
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

  public void guardarSolicitudEliminacion(SolicitudEliminacion nuevaSolicitud){
    repositorioSolicitudes.agregar(nuevaSolicitud);
  }

  public List<String> obtenerTitulosBloqueados() {
    return repositorioSolicitudes.getTitulosBloqueados();
  }

}

