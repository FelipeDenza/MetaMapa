package fuenteProxy.demo;

import agregador.AgregadorF;
import dominio.Informacion.Fuente;
import fuenteProxy.demo.adapter.AdaptadorFuenteDemo;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import dominio.Informacion.Hecho;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class FuenteDemo implements Fuente {
  private String nombre;
  Conexion conexion;
  String urlConexion;
  private LocalDateTime ultimaConsulta;
  private final List<Hecho> hechosCargados = new ArrayList<>();
  private AdaptadorFuenteDemo adaptador;
  private ScheduledExecutorService scheduler;

  public FuenteDemo(String nombre,String urlConexion, Conexion conexion, AdaptadorFuenteDemo adaptador) {
    this.urlConexion = urlConexion;
    this.conexion = conexion;
    this.adaptador = adaptador;
    this.ultimaConsulta = null;
    this.nombre = nombre;
    iniciarTareaPeriodica();

  }

  @Override
  public String getNombre() {
    return nombre;
  }
  @Override
  public boolean esExterna() {
    return true;
  }
  public List<Hecho> leerHechos(){
    return hechosCargados;
  }

  public LocalDateTime getUltimaConsulta() {
    return ultimaConsulta;
  }
  private void actualizarHechos() {
    Map<String, Object> hechoAParsear =  conexion.siguienteHecho(urlConexion, ultimaConsulta); // En lugar de hacerlo en el while lo asigna afuera para primera vez

    while(hechoAParsear != null){
      Hecho nuevoHecho = adaptador.adaptar(hechoAParsear);
      hechosCargados.add(nuevoHecho);

      // Cuando agrega ese pide el proximo y vuelve a iterar
      hechoAParsear = conexion.siguienteHecho(urlConexion, ultimaConsulta);
    }

    ultimaConsulta = LocalDateTime.now();
  }

  private void iniciarTareaPeriodica() {
    if (scheduler != null && !scheduler.isShutdown()) {
      scheduler.shutdownNow();
    }

    scheduler = Executors.newScheduledThreadPool(1);
    Runnable tarea = this::actualizarHechos;

    scheduler.scheduleAtFixedRate(tarea, 0, 60, TimeUnit.MINUTES);
  }
}
