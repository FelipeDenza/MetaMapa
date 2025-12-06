package fuenteDinamica;

import dominio.contribuyentePreg.Contribuyente;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;

import javax.persistence.Entity;
import javax.persistence.ManyToMany;
import repositorios.RepositorioHechosDinamicos;

@Entity
public class FuenteDinamica extends Fuente {

  @ManyToMany
  private List<HechoDinamico> hechosDinamicosLocales = new ArrayList<>();

  public FuenteDinamica(String nombre) {
    this.setNombre(nombre);
    this.setEsExterna(false);
  }

  protected FuenteDinamica() {} // para JPA

  @Override
  public List<Hecho> leerHechos() {
//    List<Hecho> hechos = new ArrayList<>();
//    for (HechoDinamico h : hechosDinamicosLocales) {
//      Hecho comun = new Hecho(
//          h.getFechaDelSuceso(),
//          h.getUbicacion(),
//          h.getCategoria(),
//          h.getDescripcion(),
//          h.getTitulo()
//      );
//      hechos.add(comun);
//    }
//    return hechos;
    RepositorioHechosDinamicos rd =  RepositorioHechosDinamicos.getInstance();
    List<Hecho> h = rd.buscarTodosParaColeccion();

    return h;

  }

  public List<HechoDinamico> leerHechosDinamicos() {
    return hechosDinamicosLocales;
  }


  @Override
  public boolean esExterna() {
    return false;
  }

  public void addHechosDinamicos(HechoDinamico h) {
    hechosDinamicosLocales.add(h);
  }

  public HechoDinamico crearHecho(Hecho hecho, Contribuyente contribuyente, LocalDateTime fecha, String nombreArchivo ) {
   return new HechoDinamico(
        hecho.getFechaDelSuceso(),
        hecho.getUbicacion(),
        hecho.getCategoria(),
        hecho.getDescripcion(),
        hecho.getTitulo(),
        contribuyente,
        fecha,
       nombreArchivo,
       false
    );


  }

}
