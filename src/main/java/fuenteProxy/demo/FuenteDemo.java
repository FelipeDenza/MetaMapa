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
import javax.persistence.Transient;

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

  @Transient
  private List<Hecho> cacheLocal = null;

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
    // 1. Revisa el caché LOCAL, no el global
    if (this.cacheLocal == null) {
      // 2. Si está vacío, lo llena llamando a actualizarHechos()
      this.cacheLocal = this.actualizarHechos();
    }

    // 3. Devuelve el caché local
    return this.cacheLocal;
  }

  public LocalDateTime getUltimaConsulta() {
    return ultimaConsulta;
  }

  public List<Hecho> actualizarHechos() {
      try {
          Map<String, Object> hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta);

          List<Hecho> nuevosHechos = new ArrayList<>();

          while (hechoAParsear != null) {
              Hecho nuevoHecho = adaptador.adaptar(hechoAParsear);
              nuevosHechos.add(nuevoHecho);
              hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta);
          }

          ultimaConsulta = LocalDateTime.now();

          return nuevosHechos;
      } catch (Exception e) {
          e.printStackTrace();
          System.out.println("ERROR FUENTE DEMO" + e.getMessage());
          throw new RuntimeException(e);
      }
  }
}