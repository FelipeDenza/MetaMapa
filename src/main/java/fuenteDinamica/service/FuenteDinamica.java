package fuenteDinamica.service;

import fuenteDinamica.repositorio.RepositorioFuenteDinamica;
import globalDtos.HechoDto;

public class FuenteDinamica {
  RepositorioFuenteDinamica r;

  public FuenteDinamica(RepositorioFuenteDinamica rNew) {
    this.r = rNew;
  }
  public void crearHecho(HechoDto nuevoHecho){
    r.agregar(nuevoHecho);
  }
}
