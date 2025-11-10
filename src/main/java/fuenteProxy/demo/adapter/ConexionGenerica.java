package fuenteProxy.demo.adapter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule; // Importante para LocalDateTime
import fuenteProxy.demo.Conexion;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;

import java.time.LocalDateTime;
import java.util.List;

import java.util.Map;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Transient;

@Entity
@DiscriminatorValue("GENERICA")
public class ConexionGenerica extends Conexion {
  @Transient // Le dice a Hibernate: "NO guardes este campo en la BD"
  private IProveedorDeHechos proveedor;

  @Transient // << ¡ESTE ES EL ERROR! Añade esta anotación
  private List<Map<String, Object>> bufferHechos;

  @Transient // << Este será tu próximo error si no lo añades
  private int indiceActual;

  // Le inyectamos la estrategia en el constructor
  public ConexionGenerica() {
    this.bufferHechos = null; // Empezamos sin buffer
  }



  @Override
  public Map<String, Object> siguienteHecho(String url, LocalDateTime fechaUltimaConsulta) {
    IProveedorDeHechos p = new ProveedorApiJson(url);
    // --- 1. Si no tenemos memoria, la llenamos ---
    if (this.bufferHechos == null) {
      System.out.println("Buffer vacío. Delegando al proveedor..." + p.toString());

      // ¡AQUÍ! Llama a la estrategia para llenar el buffer
      this.bufferHechos = p.obtenerHechosCompletos();
      this.indiceActual = 0;

      // Si el proveedor falló, no hay nada que hacer
      if (this.bufferHechos == null) {
        return null;
      }
    }

    // --- 2. Entregar el siguiente hecho de la memoria ---
    if (indiceActual >= this.bufferHechos.size()) {
      System.out.println("No hay más hechos en el buffer.");
      this.bufferHechos = null; // Resetea para la próxima actualización
      return null;
    }

    Map<String, Object> proximoHecho = this.bufferHechos.get(indiceActual);
    this.indiceActual++;

    System.out.println("Entregando hecho #" + this.indiceActual);
    return proximoHecho;
  }
}