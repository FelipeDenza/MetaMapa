package fuenteDinamica;

import agregador.Concenso;
import dominio.contribuyentePreg.Contribuyente;
import java.time.LocalDateTime;
import java.util.List;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;


public class FuenteDinamica implements Fuente {
  private String nombre;
  RepositorioFuenteDinamica r;

  public FuenteDinamica(String nombre,RepositorioFuenteDinamica rNew) {
    this.r = rNew;
    this.nombre = nombre;
  }

  @Override
  public String getNombre() {
    return nombre;
  }
  @Override
  public boolean esExterna() {
    return false;
  }

  public void crearHecho(Hecho hecho, Contribuyente contribuyente, LocalDateTime fecha) {
    r.agregar(new HechoDinamico(hecho, contribuyente, fecha));
  }

  @Override
  public List<Hecho> leerHechos() {
    return r.obtenerHechos();
  }

  public List<HechoDinamico> leerHechosDinamicos() {
    return r.obtenerHechosDinamico();
  }

//  public void modificarHechoDinamico(Hecho aModificar,Hecho modificado){
//    //esto es recontra rebuscado se puede agrupar repositorio y fuente para no tener que hacer estas cosas
//    //todo
//    r.getHechosSubidos().stream().filter(hD->hD.getEstado()== EstadoHechoDinamico.AMODIFICAR)
//        .forEach(hD-> {
//          if (hD.getHecho() == aModificar) hD.modificarHecho(modificado);
//        });
//  }
//



}
