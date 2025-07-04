package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;

public interface Concenso {
  void setCantidadFuentesTotales(int cantidadFuentesTotales);
  void agregarHechos(List<Hecho> hechos, Fuente fuente);
  void liberarTabla();
  List<Hecho> devolverHechosConcensuados();
}
