package fuenteProxy.demo.adapter;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;

import java.util.List;
import java.util.Map;

/**
 * Implementación de Proveedor que sabe cómo
 * hablar con nuestra API de Beeceptor (JSON sobre HTTP).
 */
public class ProveedorApiJson implements IProveedorDeHechos {

  private String urlApi;
  private ObjectMapper objectMapper;

  public ProveedorApiJson(String urlApi) {
    this.urlApi = urlApi; // La URL específica de la API
    this.objectMapper = new ObjectMapper();
    this.objectMapper.registerModule(new JavaTimeModule());
  }

  @Override
  public List<Map<String, Object>> obtenerHechosCompletos() {
    try {
      Client client = ClientBuilder.newClient();
      String jsonStr = client.target(urlApi)
          //.path("/api/hechos")
          .request(MediaType.APPLICATION_JSON)
          .get(String.class);
  System.out.println("jsonStr" + jsonStr);
      return objectMapper.readValue(jsonStr, new TypeReference<List<Map<String, Object>>>() {});

    } catch (Exception e) {
      e.printStackTrace();
      return null; // Si algo falla, devuelve null
    }
  }
}