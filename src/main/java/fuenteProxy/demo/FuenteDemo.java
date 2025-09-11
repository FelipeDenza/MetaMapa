package fuenteProxy.demo;

import dominio.Informacion.Fuente;
import fuenteProxy.demo.adapter.AdaptadorFuenteDemo;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import dominio.Informacion.Hecho;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

@Entity
public class FuenteDemo extends Fuente {

  @Transient  // ver como persistirlo
  Conexion conexion;

  @Column
  String urlConexion;

  @Column
  private LocalDateTime ultimaConsulta;

  @ManyToMany
  @JoinTable(name= "hechos_cargados")
  private  List<Hecho> hechosCargados = new ArrayList<>();

  @ManyToOne
  private AdaptadorFuenteDemo adaptador;

  protected FuenteDemo() {} //constructor vacio para JPA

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
    return hechosCargados;
  }

  public LocalDateTime getUltimaConsulta() {
    return ultimaConsulta;
  }

  public void actualizarHechos() {
    Map<String, Object> hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta); // En lugar de hacerlo en el while lo asigna afuera para primera vez

    while (hechoAParsear != null) {
      Hecho nuevoHecho = adaptador.adaptar(hechoAParsear);
      hechosCargados.add(nuevoHecho);

      // Cuando agrega ese pide el proximo y vuelve a iterar
      hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta);
    }

    ultimaConsulta = LocalDateTime.now();
  }

}