package fuenteProxy.demo;

import dominio.Informacion.Fuente;
import fuenteProxy.CacheProxy;
import fuenteProxy.demo.adapter.AdaptadorFuenteDemo;
import fuenteProxy.demo.adapter.ConexionGenerica;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.List;
import dominio.Informacion.Hecho;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;

@Entity
public class FuenteDemo extends Fuente {

  @ManyToOne(cascade = CascadeType.ALL)
  private Conexion conexion;

  @Column
  private String urlConexion;

  @Column
  private LocalDateTime ultimaConsulta;

  @ManyToOne(cascade = CascadeType.ALL)
  private AdaptadorFuenteDemo adaptador;



  public FuenteDemo() {}

  public FuenteDemo(String nombre, String urlConexion, Conexion conexion, AdaptadorFuenteDemo adaptador) {
    this.urlConexion = urlConexion;
    this.conexion = conexion;
    this.adaptador = adaptador;
    this.ultimaConsulta = null;
    this.setNombre(nombre);
    this.setEsExterna(true);

  }

  @Override
  public List<Hecho> leerHechos() {

    CacheProxy cache = CacheProxy.getInstance();
    List<Hecho> h = cache.retornarCacheDemo();

    if (h.isEmpty()) {
      actualizarHechos();

    }

    return h;

  }

  public LocalDateTime getUltimaConsulta() {
    return ultimaConsulta;
  }

  public void actualizarHechos() {
  Map<String, Object> hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta); // En lugar de hacerlo en el while lo asigna afuera para primera vez
    CacheProxy cache = CacheProxy.getInstance();
    while (hechoAParsear != null) {
      Hecho nuevoHecho = adaptador.adaptar(hechoAParsear);
      cache.retornarCacheDemo().add(nuevoHecho);

      // Cuando agrega ese pide el proximo y vuelve a iterar
      hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta);
    }

    ultimaConsulta = LocalDateTime.now();
  }
}