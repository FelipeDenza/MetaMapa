package fuenteProxy.MetaMapa;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;

import java.util.List;


//Interfaz SALIENTE -> Consume datos de otras instancias de MetaMapa
public interface ProveedorMetaMapa {
  String getHechos();
  String hechosPorColeccion();
  void crearSolicitud();
}