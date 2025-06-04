package ar.edu.utn.frba.dds.service;

import ar.edu.utn.frba.dds.dominio.Criterio.Criterio;
import ar.edu.utn.frba.dds.dominio.Informacion.Coleccion;
import ar.edu.utn.frba.dds.dominio.Informacion.FuenteDinamica;
import ar.edu.utn.frba.dds.dominio.Informacion.Hecho;
import ar.edu.utn.frba.dds.dominio.Solicitud.SolicitudEliminacion;
import java.util.List;
import java.util.stream.Collectors;
import ar.edu.utn.frba.dds.repositorio.RepositorioSolicitudes;
import ar.edu.utn.frba.dds.repositorio.RepositrioColecciones;

public class serviceAUX {
  RepositorioSolicitudes repositorioSolicitudes;
  RepositrioColecciones repositrioColecciones;
  FuenteDinamica fuenteDinamica;

 //ver si un service debe tener los dos repositorios o no;

  public serviceAUX(RepositorioSolicitudes repositorioSolicitudes,
                    RepositrioColecciones repositrioColecciones,
                    FuenteDinamica fuenteDinamica) {
    this.repositorioSolicitudes = repositorioSolicitudes;
    this.repositrioColecciones = repositrioColecciones;
    this.fuenteDinamica = fuenteDinamica;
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

  public void crearHechoDinamico(Hecho hechoNuevo){
    fuenteDinamica.agregar(hechoNuevo);
  }
}