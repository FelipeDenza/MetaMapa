package ar.edu.utn.frba.dds.Informacion;
import java.util.List;

public interface Scaneador {
  public List<Hecho> leerHechosDeArchivo(String rutaArchivo);

  //como colección y administrador scannean hechos, la interfaz la usan los dos
}
