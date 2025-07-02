package fuenteProxy.MetaMapa;


//Interfaz SALIENTE -> Consume datos de otras instancias de MetaMapa
public interface ProveedorMetaMapa {
  String getHechos();
  String hechosPorColeccion(String identificador);
  void crearSolicitud(String solicitudJson);
}