package agregador.service;

import agregador.dominio.Criterio.Criterio;
import agregador.dominio.Informacion.Coleccion;
import agregador.dominio.Informacion.DetectorDeSpam;
//import agregador.dominio.Informacion.FuenteDinamica;
import agregador.dominio.Informacion.Hecho;
import agregador.dominio.Solicitud.SolicitudEliminacion;
import java.util.List;
import java.util.stream.Collectors;
import agregador.repositorio.RepositorioSolicitudes;
import agregador.repositorio.RepositrioColecciones;

public class serviceAUX {
  RepositorioSolicitudes repositorioSolicitudes;
  RepositrioColecciones repositrioColecciones;
  DetectorDeSpam detectorDeSpam;

 //ver si un service debe tener los dos repositorios o no;

  public serviceAUX(RepositorioSolicitudes repositorioSolicitudes,
                    RepositrioColecciones repositrioColecciones,
                    DetectorDeSpam detectorDeSpam) {
    this.repositorioSolicitudes = repositorioSolicitudes;
    this.repositrioColecciones = repositrioColecciones;
    this.detectorDeSpam = detectorDeSpam;
  }

  public List<String> obtenerTitulosBloqueados() {
    return repositorioSolicitudes.getSolicitudes().stream()
        .filter(SolicitudEliminacion::estaAceptada)
        .map(SolicitudEliminacion::getTituloHecho)
        .collect(Collectors.toList());
  }


  //primer requerimiento -> Como persona administradora, deseo crear una colección.
  public void crearColeccion(Coleccion nuevaColeccion){
    repositrioColecciones.agregar(nuevaColeccion);
  }


  //segundo requerimiento -> Como persona administradora, deseo poder importar hechos desde un archivo CSV.
  public void importarCSV(String rutaArchivo) {
   //leerHechosDeArchivoCSV(rutaArchivo);
  }


  //tercer requerimiento -> Como persona visualizadora, deseo navegar todos los hechos disponibles de una colección.
  public List<Hecho> navegarColeccion(Coleccion coleccionANavegar){
    return coleccionANavegar.obtenerHechos(this.obtenerTitulosBloqueados());
  }


  //cuarto requerimiento -> Como persona visualizadora, deseo navegar los hechos disponibles de una colección, aplicando filtros.
  public List<Hecho> navegarColeccionConFiltro(Coleccion coleccionANavegar,List<Criterio> filtros){
    return coleccionANavegar.obtenerHechos(this.obtenerTitulosBloqueados()).stream()
        .filter(h-> filtros.stream().allMatch(f-> f.aplica(h)))
        .collect(Collectors.toList());
  }

  //quinto Requerimiento Hcho
  public void crearSolicitudEliminacion(SolicitudEliminacion nuevaSolicitud){
    repositorioSolicitudes.agregar(nuevaSolicitud);
  }

 //sexto Requerimiento -> Como persona administradora, deseo poder aceptar o rechazar la solicitud de eliminación de un hecho.
  public void aceptarSolicitudEliminacion(SolicitudEliminacion solicitud){
    solicitud.aceptar();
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

