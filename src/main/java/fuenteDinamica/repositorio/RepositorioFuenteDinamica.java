package fuenteDinamica.repositorio;

import java.util.ArrayList;
import java.util.List;

import globalDtos.HechoDto;


public class RepositorioFuenteDinamica {
  List<HechoDto> hechosSubidos = new ArrayList<HechoDto>();


  public void agregar(HechoDto hechoNuevo) {
    hechosSubidos.add(hechoNuevo);
  }

  public List<HechoDto> obtenerHechos() {
    return hechosSubidos;
  }



}







