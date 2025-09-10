package fuenteProxy.MetaMapa;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import dominio.Solicitud.SolicitudEliminacion;
import jakarta.ws.rs.client.ClientBuilder;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import org.json.JSONArray;
import org.json.JSONObject;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;

public class FuenteMetaMapa implements Fuente {
  private final String nombre;
  private final String baseUrl;
  private final Client client;
  private List<Hecho> copiasLocales= new ArrayList<>();

  public FuenteMetaMapa(String nombre,String baseUrl) {
    this.nombre = nombre;
    this.baseUrl = baseUrl;
    this.client = ClientBuilder.newClient();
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
    return copiasLocales;
  }

  public void actualizarHechos() {
    String jsonStr = client.target(baseUrl)
                     .path("/hechos")
                     .request(MediaType.APPLICATION_JSON)
                     .get(String.class);
      copiasLocales.addAll(pasarJsonStrAListaHechos(jsonStr));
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
            .post(Entity.json(solicitudJson.toString()));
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
    return new Hecho (
        fecha,
        ubicacion,
        obj.getString("categoria"),
        obj.getString("descripcion"),
        obj.getString("titulo")
    );
  }
}


