package fuenteProxy.MetaMapa;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;

import java.util.List;


//Interfaz SALIENTE -> Consume datos de otras instancias de MetaMapa
public interface ProveedorMetaMapa {
  List<Hecho> getHechos();
  List<Hecho> hechosPorColeccion();
  void crearSolicitud();
}