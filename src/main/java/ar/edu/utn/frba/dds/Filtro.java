package ar.edu.utn.frba.dds;

import java.util.AbstractMap;

public class Filtro {
  public String titulo;
  public String descripcion;
  public String categoria;
  public AbstractMap.SimpleEntry<Integer,Integer> ubicacion;
  public String fechaDelSuceso;
  public String fechaDeCarga; //fecha que se creo el hecho
  public String provenienteDe;



  public Filtro(String titulo, String descripcion, String categoría,
                String ubicación, String fecha, String fechaDeCarga,
                String origen, String contenidoMultimedia) {

    //como no tenemos todavia los recursos por ejemplo para pasar de latitud y longitud a una
    // ubicación, por ejemplo (123,23) = ARGETINA, todavia no aplicamos el filtro sino que
    // dejamos el espacio para ponerlo despues.


    this.titulo = titulo;
    this.descripcion = descripcion;
    this.categoria = categoria;
    this.ubicacion = ubicacion;
    this.fechaDelSuceso = fecha;
    this.fechaDeCarga = fechaDeCarga;
    this.provenienteDe = origen;
  }
}
