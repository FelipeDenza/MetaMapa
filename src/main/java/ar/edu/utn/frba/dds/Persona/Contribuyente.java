package ar.edu.utn.frba.dds.Persona;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import ar.edu.utn.frba.dds.Solicitud;
import ar.edu.utn.frba.dds.SolicitudesEliminacion;

public class Contribuyente extends Visualizador{
  private static final int EDAD_MINIMA = 18;
  private String nombre;
  private String apellido;
  private int edad;

  public Contribuyente(String nombre){
    this.nombre = nombre;
  }

  private void setApellido(String apellido){
    this.apellido = apellido;
  }
  private void setEdad(int edad){
    this.edad = edad;
  }

  private void publicarHecho(String rutaHecho,int edad){
    if(edad < EDAD_MINIMA){
      new Exception("La edad mínima para publicar un hecho es de 18 años");
    }
    this.edad= edad;
    Hecho nuevoHecho= new Hecho(rutaHecho);
    nuevoHecho.publicarHecho();
  }

  private void solicitarEliminarHecho(Solicitud solicitud){
    SolicitudesEliminacion.agregarSolicitud(solicitud);
  }
  // consultar pasamanos.


}
