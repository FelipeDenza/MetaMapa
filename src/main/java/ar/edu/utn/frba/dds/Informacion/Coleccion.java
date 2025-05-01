package ar.edu.utn.frba.dds.Informacion;
import java.util.ArrayList;
import java.util.List;


public class Coleccion {
  private String titulo;
  private String descripcion;
  private List<Hecho> listaColecion= new ArrayList<Hecho>();

    public Coleccion(String titulo, String descripcion) {
      this.titulo = titulo;
      this.descripcion = descripcion;
    }

  public List<Hecho> getHechos() {//ver los hechos habilitados
      return listaColecion;
  }

  public void agregarHecho(Hecho hecho){
      listaColecion.add(hecho);
    }

}
