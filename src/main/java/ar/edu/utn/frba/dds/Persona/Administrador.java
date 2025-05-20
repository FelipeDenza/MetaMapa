package ar.edu.utn.frba.dds.Persona;
import ar.edu.utn.frba.dds.ScannerHechos;
import ar.edu.utn.frba.dds.Informacion.Coleccion;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import ar.edu.utn.frba.dds.Informacion.Scaneador;
import ar.edu.utn.frba.dds.Solicitud;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Administrador extends Contribuyente  {
//   private List<Coleccion> colecciones = new ArrayList<Coleccion>();



//   public Administrador(String nombre) {
//     super(nombre);
//   }


//   public Coleccion crearColeccion(String titulo, String descripcion, String rutaAsociada) {
//     Coleccion nuevaColecion = new Coleccion(titulo,descripcion,rutaAsociada);
//     colecciones.add(nuevaColecion); //  <<< ver lo de la fuente y como crearla bien >>>
//     return nuevaColecion;
//   }


//   public List<Hecho> leerHechosDeArchivo(String rutaHecho) {
//     ScannerHechos scanner = new ScannerHechos();
//     return scanner.readCSV(rutaHecho);
//   }


//   public void responderSolicitud(List<Solicitud> solicitudes) {
//     Scanner scanner = new Scanner(System.in);
//     List<Solicitud> aEliminar = new ArrayList<>();

//     solicitudes.forEach(solicitudActual -> {
//       System.out.println("Hecho: " + solicitudActual.getHecho().getTitulo());
//       System.out.println("Descripción: " + solicitudActual.getDescripcion());
//       System.out.print("¿Deseas eliminarlo? (s/n): ");
//       String respuesta = scanner.nextLine();

//       if(respuesta.equals("s")) {
//         aEliminar.add(solicitudActual);
//         solicitudActual.getHecho().cambiarEstado();
//       }

//     });

//     solicitudes.removeAll(aEliminar);
//     scanner.close();
//   }
// /* ->-> Consultar si debe ser así:
// acceptarSolicitud(hecho);
// rechazarSolicitud(hecho);
// */


//   public void exponerColeccion(){
//     //expone la colección en la biblioteca para que cualquiera pueda acceder a ella,
//     // el tema con esto es ver que pasa si expongo la colección y luego modifico la colección,
//     // tambien se debe modificar en la biblioteca
//   }
}


