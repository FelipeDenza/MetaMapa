package fuenteProxy.demo.adapter;


import fuenteProxy.demo.Conexion;

import java.time.LocalDateTime;
import java.util.List;

import java.util.Map;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Transient;

@Entity
@DiscriminatorValue("GENERICA")
public class ConexionGenerica extends Conexion {
  @Transient
  private IProveedorDeHechos proveedor;

  @Transient
  private List<Map<String, Object>> bufferHechos;

  @Transient
  private int indiceActual;


  public ConexionGenerica() {
    this.bufferHechos = null;
  }



  @Override
  public Map<String, Object> siguienteHecho(String url, LocalDateTime fechaUltimaConsulta) {
    IProveedorDeHechos p = new ProveedorApiJson(url);
    if (this.bufferHechos == null) {

      this.bufferHechos = p.obtenerHechosCompletos();
      this.indiceActual = 0;

      if (this.bufferHechos == null) {
        return null;
      }
    }

    if (indiceActual >= this.bufferHechos.size()) {
      this.bufferHechos = null;
      return null;
    }

    Map<String, Object> proximoHecho = this.bufferHechos.get(indiceActual);
    this.indiceActual++;

    return proximoHecho;
  }
}