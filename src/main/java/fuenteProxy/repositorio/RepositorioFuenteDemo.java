package fuenteProxy.repositorio;

import java.util.ArrayList;
import java.util.List;

import globalDtos.HechoDto;


public class RepositorioFuenteDemo {
  List<HechoDto> hechosFuenteDemo = new ArrayList<HechoDto>();

  public void agregar(HechoDto hechoNuevo) {
    hechosFuenteDemo.add(hechoNuevo);
  }

  //agregar metodo para mostrar los hechos -> lo pide el req2

}
