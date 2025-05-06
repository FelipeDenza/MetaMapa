package ar.edu.utn.frba.dds.Persona;
import ar.edu.utn.frba.dds.Informacion.Coleccion;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import java.util.List;
import ar.edu.utn.frba.dds.Filtro;
public class Visualizador{

  public List<Hecho> navegarHechos(Coleccion coleccion){
    return coleccion.getHechos();
  }
/*
  class Filtro{
   filtroTitulo;
   descripcion;
   categoría;
   ubicación;
   fecha;
   fechaDeCarga;
   origen;
*/
public List<Hecho> navegarHechos(Coleccion coleccion, Filtro filtro) {
  return coleccion.getHechos();
}

public List<Hecho> navegarHechosConFiltros(Coleccion coleccion, Filtro filtro) {
  return coleccion.getHechos().stream()
      .filter(h -> filtrar(filtro, h)).toList();
}

private boolean filtrar(Filtro filtro, Hecho hecho){
  return true; //consultar!
}

  //private boolean coincide(String filtroValor, String hechoValor) {
  //  return filtroValor == null || filtroValor.isEmpty() || hechoValor.equalsIgnoreCase(filtroValor);
  //}

  /*private List<Hecho> aplicarFiltros(Coleccion coleccion){

  }*/

  /*  public void publicarHecho(String rutaHecho,int edad){
    if(edad < EDAD_MINIMA){
      new Exception("La edad mínima para publicar un hecho es de 18 años");
    }
    Hecho nuevoHecho= new Hecho();
    nuevoHecho.publicarHecho();
  }*/
}