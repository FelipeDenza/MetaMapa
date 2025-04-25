package ar.edu.utn.frba.dds.Persona;
import ar.edu.utn.frba.dds.Informacion.Coleccion;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import java.util.ArrayList;
import java.util.List;



public class Administrador extends Contribuyente {
  private List<Coleccion> colecciones= new ArrayList<Coleccion>();

  public Administrador(String nombre){
    super(nombre);
  }


  private void crearColeccion(String titulo, String descripcion){
    colecciones.add(new Coleccion(titulo,descripcion));
  }

  private void llenarColecion( int indiceColecion, List<Hecho> hecho){
    for(int i=0; i<hecho.size(); i++) {
      colecciones.get(indiceColecion).agregarHecho(hecho.get(i));
    }
  }

  private Hecho importHecho(String rutaHecho){
    return new Hecho(rutaHecho);
  }

  private void responderSolicitud()
}