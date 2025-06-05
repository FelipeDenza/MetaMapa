package fuenteProxy.dominio.MetaMapa;
import globalDtos.HechoDto;

import java.util.List;


//Interfaz SALIENTE -> Consume datos de otras instancias de MetaMapa
public interface ProveedorMetaMapa {
  List<HechoDto> getHechos();
  List<HechoDto> hechosPorColeccion();
  void crearSolicitud();
}