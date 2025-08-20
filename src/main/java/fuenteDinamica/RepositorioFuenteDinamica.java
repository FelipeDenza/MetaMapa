package fuenteDinamica;

import agregador.Concenso;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import dominio.Informacion.EstadoHechoDinamico;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;


public class RepositorioFuenteDinamica {
  List<HechoDinamico> hechosSubidos = new ArrayList<HechoDinamico>();


  public void agregar(HechoDinamico hechoNuevo) {
    hechosSubidos.add(hechoNuevo);
  }

  public List<Hecho> obtenerHechos() {
    return hechosSubidos.stream().
        filter(hD->hD.getEstado()!= EstadoHechoDinamico.RECHAZADO)
        .map(HechoDinamico::getHecho)
        .collect(Collectors.toList());
  }

  public List<HechoDinamico> obtenerHechosDinamico() {
    return hechosSubidos.stream().
        filter(hD->hD.getEstado()!= EstadoHechoDinamico.RECHAZADO)
        .collect(Collectors.toList());
  }
  public boolean estaHecho(HechoDinamico h) {
    return hechosSubidos.contains(h);
  }

  public List<HechoDinamico> getHechosSubidos() {
    return hechosSubidos;
  }
}







