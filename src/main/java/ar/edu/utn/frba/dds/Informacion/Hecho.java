package ar.edu.utn.frba.dds.Informacion;

import java.util.AbstractMap.SimpleEntry;

public class Hecho {
//como la latitud y longitud van juntas decidimos ponerlas en una tupla en "ubicacion"
// ubicacion (latitud,longitud)

  private String titulo;
  private String descripcion;
  private String categoria;
  private SimpleEntry<Integer,Integer> ubicacion;
  private String fechaDelSuceso;
  private String fechaDeCarga; //fecha que se creo el hecho
  private String provenienteDe;



  private String nombreContribuyente;


  public boolean bloqueado = false;

  public Hecho(String fecha, SimpleEntry<Integer,Integer>  ubicación, String categoría, String descripcion, String titulo) {
    this.fechaDelSuceso = fecha;
    this.ubicacion = ubicación;
    this.categoria = categoría;
    this.descripcion = descripcion;
    this.titulo = titulo;
    //fechaDeCarga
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

  public SimpleEntry<Integer, Integer> getUbicacion() {
    return ubicacion;
  }

  public String getFechaDelSuceso() {
    return fechaDelSuceso;
  }

  public String getFechaDeCarga() {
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
