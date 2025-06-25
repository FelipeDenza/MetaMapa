package fuenteDinamica;

import java.util.ArrayList;
import java.util.List;

import dominio.Informacion.Hecho;


public class RepositorioFuenteDinamica {
  List<Hecho> hechosSubidos = new ArrayList<Hecho>();


  public void agregar(Hecho hechoNuevo) {
    hechosSubidos.add(hechoNuevo);
  }

  public List<Hecho> obtenerHechos() {
    return hechosSubidos;
  }



}







