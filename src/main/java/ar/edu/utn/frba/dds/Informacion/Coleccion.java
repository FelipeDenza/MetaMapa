package ar.edu.utn.frba.dds.Informacion;
import ar.edu.utn.frba.dds.Filtro;
import ar.edu.utn.frba.dds.ScannerHechos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class Coleccion implements Scaneador{
  private String titulo;
  private String descripcion;
  private String rutaAsociada;
  private List<Hecho> listaColecion= new ArrayList<Hecho>();

  public Coleccion(String titulo, String descripcion,String rutaAsociada) {
      this.titulo = titulo;
      this.descripcion = descripcion;
      this.rutaAsociada = rutaAsociada;
      if(rutaAsociada != null) {
        this.listaColecion = leerHechosDeArchivo(rutaAsociada);
      }
    }

  public List<Hecho> getHechos() {//ver los hechos habilitados
      return listaColecion;
  }

  public List<Hecho> getHechosFiltrados(Filtro filtros) {
    Predicate<Hecho> filtroCompuesto = filtros.getFiltros()
        .stream()
        .reduce(h -> true, Predicate::and);

    return listaColecion.stream()
        .filter(filtroCompuesto)
        .collect(Collectors.toList());
  }

  public void agregarHecho(Hecho hecho){
      listaColecion.add(hecho);
    }

  public List<Hecho> leerHechosDeArchivo(String rutaArchivo) {
  //  List<Hecho> listaConCriterio = new ArrayList<Hecho>();
    /// /*****
  //    return listaConCriterio;
    ScannerHechos scanner = new ScannerHechos();
    return scanner.readCSV(rutaArchivo);
  }
}
