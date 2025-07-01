package fuenteDinamica;

import java.util.List;
import dominio.Informacion.EstadoHechoDinamico;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;


public class FuenteDinamica implements Fuente {
  RepositorioFuenteDinamica r;

  public FuenteDinamica(RepositorioFuenteDinamica rNew) {
    this.r = rNew;
  }

  public void crearHecho(Hecho nuevoHecho) {
    r.agregar(new HechoDinamico(nuevoHecho));
  }

  public List<Hecho> leerHechos() {
    return r.obtenerHechos();
  }

  public void modificarHechoDinamico(Hecho aModificar,Hecho modificado){
    //esto es recontra rebuscado se puede agrupar repositorio y fuente para no tener que hacer estas cosas
    //todo
    r.getHechosSubidos().stream().filter(hD->hD.getEstado()== EstadoHechoDinamico.AMODIFICAR)
        .forEach(hD-> {
          if (hD.getHecho() == aModificar) hD.modificarHecho(modificado);
        });
  }
}
