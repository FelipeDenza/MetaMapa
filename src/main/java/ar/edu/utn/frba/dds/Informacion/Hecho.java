package ar.edu.utn.frba.dds.Informacion;


public class Hecho {
  private String rutaHecho;

  public Hecho(String rutaHecho){
    this.rutaHecho = rutaHecho;
  }

  public  void publicarHecho(){

  }//deberia publicarlo el contribuyente

  private String getRutaHecho(){
    return rutaHecho;
  }
}
