package ar.edu.utn.frba.dds.Persona;
import ar.edu.utn.frba.dds.Informacion.Coleccion;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import ar.edu.utn.frba.dds.Solicitud;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Administrador extends Contribuyente {
  private List<Coleccion> colecciones= new ArrayList<Coleccion>();



  public Administrador(String nombre) {
    super(nombre);
  }


  private void crearColeccion(String titulo, String descripcion) {
    Coleccion nuevaColecion = new Coleccion(titulo,descripcion);
    colecciones.add(nuevaColecion); //  <<< ver lo de la fuente y como crearla bien >>>
  }



  //private Hecho importHecho(String rutaHecho) {
  //
  // }



  public void responderSolicitud(List<Solicitud> solicitudes) {
    Scanner scanner = new Scanner(System.in);

    solicitudes.forEach(solicitudActual -> {
      System.out.println("Hecho: " + solicitudActual.getHecho());
      System.out.println("Descripción: " + solicitudActual.getDescripcion());
      System.out.print("¿Deseas eliminarlo? (s/n): ");
      String respuesta = scanner.nextLine();

      if(respuesta.equals("s")) {
        solicitudes.remove(solicitudActual);
        solicitudActual.getHecho().cambiarEstado();
      }

    });
    scanner.close();
  }
/*
acceptarSolicitud(hecho);
rechazarSolicitud(hecho);
*/


  public void exponerColeccion(){
    //expone la colección en la biblioteca para que cualquiera pueda acceder a ella,
    // el tema con esto es ver que pasa si expongo la colección y luego modifico la colección,
    // tambien se debe modificar en la biblioteca
  }
}


