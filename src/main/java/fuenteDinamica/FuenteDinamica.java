package fuenteDinamica;

import java.util.List;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;


public class FuenteDinamica implements Fuente {
  RepositorioFuenteDinamica r;

  public FuenteDinamica(RepositorioFuenteDinamica rNew) {
    this.r = rNew;
  }

  public void crearHecho(Hecho nuevoHecho) {
    r.agregar(nuevoHecho);
  }

  public List<Hecho> leerHechos() {
    return r.obtenerHechos();
  }
}
