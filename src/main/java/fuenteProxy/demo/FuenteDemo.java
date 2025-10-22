package fuenteProxy.demo;

import dominio.Informacion.Fuente;
import fuenteProxy.CacheProxy;
import fuenteProxy.demo.adapter.AdaptadorFuenteDemo;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;
import dominio.Informacion.Hecho;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Transient;

@Entity
public class FuenteDemo extends Fuente {

  @ManyToOne
  private Conexion conexion;

  @Column
  private String urlConexion;

  @Column
  private LocalDateTime ultimaConsulta;

  @ManyToOne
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
    return cache.retornarCacheDemo();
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