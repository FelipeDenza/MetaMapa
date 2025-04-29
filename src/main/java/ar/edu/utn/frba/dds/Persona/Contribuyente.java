package ar.edu.utn.frba.dds.Persona;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import ar.edu.utn.frba.dds.Solicitud;

public class Contribuyente extends Visualizador{
  private static final int EDAD_MINIMA = 18;
  private String nombre;
  private String apellido;
  private int edad;

  public Contribuyente(String nombre){
    this.nombre = nombre;
  }

  public void setApellido(String apellido){
    this.apellido = apellido;
  }
  public void setEdad(int edad){
    this.edad = edad;
  }

  public void publicarHecho(String rutaHecho,int edad){
    if(edad < EDAD_MINIMA){
      new Exception("La edad mínima para publicar un hecho es de 18 años");
    }
    this.edad= edad;
    Hecho nuevoHecho= new Hecho(rutaHecho);
    nuevoHecho.publicarHecho(); //modificar porque el hecho lo publica el contribuyente
  }


  public Solicitud solicitarEliminarHecho(Hecho hecho, String solicitud){
    return  new Solicitud(hecho,solicitud); //mas adelante tirar exception si no existe hecho

    // uso este metodo en el main, guardo la variable del return  y luego la solicut
    // se guarda en el archivero de la biblioteca
  }


}
