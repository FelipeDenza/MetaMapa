package ar.edu.utn.frba.dds.Persona;
import ar.edu.utn.frba.dds.Informacion.Coleccion;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import ar.edu.utn.frba.dds.Solicitud;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Administrador extends Contribuyente {
  private List<Coleccion> colecciones= new ArrayList<Coleccion>();
  private Map<Integer,String> identificador= new HashMap<>();


  public Administrador(String nombre){
    super(nombre);
  }


  private void crearColeccion(String titulo, String descripcion){
    Coleccion nuevaColecion = new Coleccion(titulo,descripcion);
    int indiceDispoinble = indiceDisponible(identificador);
    colecciones.add(nuevaColecion);
    identificador.put(indiceDispoinble,titulo);
  }


  //en el archivo main hago un input donde muestro los titulos asociados a un numero,
  //ese numero debe ser el indice, entonces lo mando directo a la funcion

  public void editarColeccion(int indiceSolicitado, List<Hecho> hechos){
  for(int i=0; i<hechos.size(); i++){
    colecciones.get(indiceSolicitado).agregarHecho(hechos.get(i));
    }
  }

  private int indiceDisponible(Map<Integer,String> identificador){
    int i=0;
        while(identificador.containsKey(i)) {
          i++;
        }

        return i;
  }

  private Hecho importHecho(String rutaHecho){
    return new Hecho(rutaHecho);
  }

  public void responderSolicitud(List<Solicitud> solicitudes){
    Scanner scanner = new Scanner(System.in);

    for(int i=solicitudes.size()-1; i>=0; i--){
      System.out.println("Hecho: " + solicitudes.get(i).getHecho());
      System.out.println("Descripción: " + solicitudes.get(i).getDescripcion());
      System.out.print("¿Deseas eliminarlo? (s/n): ");

      String respuesta = scanner.nextLine();
      if(respuesta.equals("s")){
        solicitudes.remove(i);
        //quitar el hecho de Biblioteca, ver que pasa si el hecho forma parte de una colección
      }
    }

    scanner.close();
  }

  public void exponerColeccion(){
    //expone la colección en la biblioteca para que cualquiera pueda acceder a ella,
    // el tema con esto es ver que pasa si expongo la colección y luego modifico la colección,
    // tambien se debe modificar en la biblioteca
  }
}


