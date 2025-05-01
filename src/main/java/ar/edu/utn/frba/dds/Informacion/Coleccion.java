package ar.edu.utn.frba.dds.Informacion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Coleccion implements Scaneador{
  private String titulo;
  private String descripcion;
  private String rutaAsociada;
  private List<Hecho> listaColecion= new ArrayList<Hecho>();

  public Coleccion(String titulo, String descripcion,String rutaAsociada) {
      this.titulo = titulo;
      this.descripcion = descripcion;
      this.rutaAsociada = rutaAsociada;
      this.listaColecion = leerHechosDeArchivo(rutaAsociada);
    }

  public List<Hecho> getHechos() {//ver los hechos habilitados
      return listaColecion;
  }

  public void agregarHecho(Hecho hecho){
      listaColecion.add(hecho);
    }

  public List<Hecho> leerHechosDeArchivo(String rutaArchivo) {
    List<Hecho> listaConCriterio= new ArrayList<Hecho>();
    /// /*****
      return listaConCriterio;
  }
}
