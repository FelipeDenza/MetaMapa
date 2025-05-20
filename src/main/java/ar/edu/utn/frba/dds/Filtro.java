package ar.edu.utn.frba.dds;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@FunctionalInterface
public interface Filtro {
    boolean aplica(Hecho hecho);
}


// public class Filtro {
  // private final List<Predicate<Hecho>> filtros = new ArrayList<>();

  // public void porTitulo(String titulo) {
  //   Predicate<Hecho> porTitulo = h -> h.getTitulo().contains(titulo);
  //   filtros.add(porTitulo);
  // }

  // public void porDescripcion(String descripcion) {
  //   Predicate<Hecho> porDescripcion = h -> h.getDescripcion().contains(descripcion);
  //   filtros.add(porDescripcion);
  // }

  // public void porCategoria(String categoria) {
  //   Predicate<Hecho> porCategoria = h -> h.getCategoria().equals(categoria);
  //   filtros.add(porCategoria);
  // }

  // public void porUbicacion(Ubicacion ubicacion) {

  //   //como no tenemos todavia los recursos por ejemplo para pasar de latitud y longitud a una
  //   // ubicación, por ejemplo (123,23) = ARGETINA, todavia no aplicamos el filtro sino que
  //   // dejamos el espacio para ponerlo despues.
  // }

  // public void porFechaDelSuceso(LocalDate fecha) {
  //   Predicate<Hecho> porFechaDelSuceso = h -> h.getFechaDelSuceso().equals(fecha);
  //   filtros.add(porFechaDelSuceso);
  // }

  // public void porAnioDelSuceso(int anio) {
  //   Predicate<Hecho> porFechaDelSuceso = h -> h.getFechaDelSuceso().getYear() == anio;
  //   filtros.add(porFechaDelSuceso);
  // }

  // public void porFechaDeCarga(LocalDate fecha) {
  //   Predicate<Hecho> porFechaDeCarga = h -> h.getFechaDeCarga().equals(fecha);
  //   filtros.add(porFechaDeCarga);
  // }

  // public void porOrigen(String origen) {
  //   Predicate<Hecho> porOrigen = h -> h.getProvenienteDe().equals(origen);
  //   filtros.add(porOrigen);
  // }

  // public void porNombreContribuyente(String nombreContribuyente) {
  //   Predicate<Hecho> porNombreContribuyente = h -> h.getNombreContribuyente().equals(nombreContribuyente);
  //   filtros.add(porNombreContribuyente);
  // }

  // public void limpiarFiltros() {
  //   filtros.clear();
  // }

  // public List<Predicate<Hecho>> getFiltros() {
  //   return filtros;
  // }

// }


