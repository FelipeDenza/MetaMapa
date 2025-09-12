package fuenteProxy.MetaMapa;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import dominio.Solicitud.SolicitudEliminacion;
import fuenteProxy.CacheProxy;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Transient;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Client;
import javax.ws.rs.core.MediaType;
import java.util.stream.IntStream;
import org.json.JSONArray;
import org.json.JSONObject;

@Entity
public class FuenteMetaMapa extends Fuente {

  @Id
  @GeneratedValue
  private Long id;

  @Column
  private String baseUrl;

  @Transient
  private Client client; //ver que hacer

  public FuenteMetaMapa() {}

  public FuenteMetaMapa(String nombre,String baseUrl) {
    this.setNombre(nombre);
    this.baseUrl = baseUrl;
    this.client = ClientBuilder.newClient();
    this.setEsExterna(true);
  }

  @Override
  public List<Hecho> leerHechos() {
    CacheProxy cache = CacheProxy.getInstance();
    return cache.retornarCacheMetaMapa();
  }

  public void actualizarHechos() {
    CacheProxy cache = CacheProxy.getInstance();

    String jsonStr = client.target(baseUrl)
        .path("/hechos")
        .request(MediaType.APPLICATION_JSON)
        .get(String.class);
    cache.retornarCacheMetaMapa().addAll(pasarJsonStrAListaHechos(jsonStr));
  }

  public List<Hecho> leerHechosDe(String handle) {
    String jsonStr = client.target(baseUrl)
        .path("/colecciones")
        .path(handle)
        .request(MediaType.APPLICATION_JSON)
        .get(String.class);
    return pasarJsonStrAListaHechos(jsonStr);
  }

  public void subirSolicitud(SolicitudEliminacion solicitud) {
    JSONObject solicitudJson = new JSONObject();

    solicitudJson.put("tituloHecho", solicitud.getTituloHecho());
    solicitudJson.put("motivo", solicitud.getMotivo());
    solicitudJson.put("estado", solicitud.getEstado());

    client.target(baseUrl)
        .path("/solicitudes")
        .request(MediaType.APPLICATION_JSON)
        .post(javax.ws.rs.client.Entity.json(solicitudJson.toString())); //ponemos el nombre completo de Entity
  }                                                                       // y no importamos porque sino choca con el entity de la db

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
    LocalDateTime fecha = LocalDateTime.parse(obj.getString("fecha"));
    Ubicacion ubicacion = new Ubicacion(obj.getInt("longitud"), obj.getInt("latitud"));
    return new Hecho (
        fecha,
        ubicacion,
        obj.getString("categoria"),
        obj.getString("descripcion"),
        obj.getString("titulo")
    );
  }
}
