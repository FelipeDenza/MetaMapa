package ar.edu.utn.frba.dds.Persona;
import ar.edu.utn.frba.dds.Informacion.Coleccion;
import ar.edu.utn.frba.dds.Informacion.Hecho;



public class Administrador extends Contribuyente {

  public Administrador(String nombre){
    super(nombre);
  }


  private Coleccion crearColeccion(String titulo, String descripcion){
    return new Coleccion(titulo,descripcion);
  }


  private Hecho importHecho(String rutaHecho){
    return new Hecho(rutaHecho);
  }
}