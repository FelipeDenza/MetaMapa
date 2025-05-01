package ar.edu.utn.frba.dds.Informacion;


public class Hecho {

  private String titulo;
  private String descripcion;
  private String categoria;
  private String ubicacion;
  private String fecha;
  private String fechaDeCarga;
  private String origen;
  private String contenidoMultimedia;


  private String nombreContribuyente;


  public boolean bloqueado = false;

  public Hecho(String fecha, String ubicación, String categoría, String descripcion, String titulo) {
    this.fecha = fecha;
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

  public String getUbicacion() {
    return ubicacion;
  }

  public String getFecha() {
    return fecha;
  }

  public String getFechaDeCarga() {
    return fechaDeCarga;
  }

  public String getOrigen() {
    return origen;
  }

  public String getContenidoMultimedia() {
    return contenidoMultimedia;
  }

  public String getNombreContribuyente() {
    return nombreContribuyente;
  }

  public boolean isBloqueado() {
    return bloqueado;
  }
}
