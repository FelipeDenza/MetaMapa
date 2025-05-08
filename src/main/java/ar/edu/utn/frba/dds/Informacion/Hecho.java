package ar.edu.utn.frba.dds.Informacion;

import java.time.LocalDate;
import java.util.AbstractMap.SimpleEntry;
import ar.edu.utn.frba.dds.Ubicacion;

public class Hecho {
//como la latitud y longitud van juntas decidimos ponerlas en una tupla en "ubicacion"
// ubicacion (latitud,longitud)

  private String titulo;
  private String descripcion;
  private String categoria;
  private Ubicacion ubicacion;
  private LocalDate fechaDelSuceso;
  private LocalDate fechaDeCarga; //fecha que se creo el hecho
  private String provenienteDe;

  private String nombreContribuyente;
  public boolean bloqueado = false;


  public Hecho(LocalDate fecha, Ubicacion ubicación,
               String categoría, String descripcion, String titulo) {

    this.fechaDelSuceso = fecha;
    this.ubicacion = ubicación;
    this.categoria = categoría;
    this.descripcion = descripcion;
    this.titulo = titulo;
  }


  public  void publicarHecho(){

  }//deberia publicarlo el contribuyente


  public void cambiarEstado(){
    this.bloqueado = true;
  } // agregar logica que solo se puedan leer los hechos con estado false


  public String getTitulo() {
    return titulo;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public String getCategoria() {
    return categoria;
  }

  public Ubicacion getUbicacion() {
    return ubicacion;
  }

  public LocalDate getFechaDelSuceso() {
    return fechaDelSuceso;
  }

  public LocalDate getFechaDeCarga() {
    return fechaDeCarga;
  }

  public String getProvenienteDe() {
    return provenienteDe;
  }

  public String getNombreContribuyente() {
    return nombreContribuyente;
  }

  public boolean isBloqueado() {
    return bloqueado;
  }
}
