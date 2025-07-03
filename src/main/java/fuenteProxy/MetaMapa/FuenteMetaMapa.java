package fuenteProxy.MetaMapa;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import dominio.Solicitud.SolicitudEliminacion;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.IntStream;
import org.json.JSONArray;
import org.json.JSONObject;

public class FuenteMetaMapa implements Fuente {
  private final ProveedorMetaMapa externo;
  private final String nombre;

  public FuenteMetaMapa(String nombre,ProveedorMetaMapa externo) {
    this.externo = externo;
    this.nombre = nombre;
  }

  @Override
  public String getNombre() {
    return nombre;
  }
  @Override
  public boolean esExterna() {
    return true;
  }

  @Override
  public List<Hecho> leerHechos() {
    String jsonStr = externo.getHechos();
    return pasarJsonStrAListaHechos(jsonStr);
  }

  public List<Hecho> leerHechosDe(String handle) {
    String jsonStr = externo.hechosPorColeccion(handle);
    return pasarJsonStrAListaHechos(jsonStr);
  }

  public void subirSolicitud(SolicitudEliminacion solicitud) {
      JSONObject solicitudJson = new JSONObject();

      solicitudJson.put("tituloHecho", solicitud.getTituloHecho());
      solicitudJson.put("motivo", solicitud.getMotivo());
      solicitudJson.put("estado", solicitud.getEstado());

      String json = solicitudJson.toString();

      externo.crearSolicitud(json);
  }

  private List<Hecho> pasarJsonStrAListaHechos(String jsonStr) {
    JSONArray arrayJson = new JSONArray(jsonStr);

    return IntStream.range(0, arrayJson.length())
        .mapToObj(i -> {
          JSONObject obj = arrayJson.getJSONObject(i);
          return jsonAHecho(obj);
        })
        .toList();
  }

  private Hecho jsonAHecho(JSONObject obj) {
    LocalDate fecha = LocalDate.parse(obj.getString("fecha"));
    Ubicacion ubicacion = new Ubicacion(obj.getInt("longitud"), obj.getInt("latitud"));
    return new Hecho (fecha, ubicacion, obj.getString("categoria"), obj.getString("descripcion"), obj.getString("titulo"));
  }
}


