package fuenteDinamica;

import dominio.contribuyentePreg.Contribuyente;
import java.time.LocalDateTime;
import java.util.List;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;

import javax.persistence.Entity;
import javax.persistence.Column;
import javax.persistence.Transient;

@Entity
public class FuenteDinamica extends Fuente {

  @Transient
  RepositorioFuenteDinamica r; //ver

  public FuenteDinamica(String nombre,RepositorioFuenteDinamica rNew) {
    this.r = rNew;
    this.setNombre(nombre);
    this.setEsExterna(false);
  }

  protected FuenteDinamica() {} // para JPA

  @Override
  public List<Hecho> leerHechos() {
    return r.obtenerHechos();
  }

  @Override
  public boolean esExterna() {
    return false;
  }

  public void crearHecho(Hecho hecho, Contribuyente contribuyente, LocalDateTime fecha) {
    r.agregar(new HechoDinamico(
        hecho.getFechaDelSuceso(),
        hecho.getUbicacion(),
        hecho.getCategoria(),
        hecho.getDescripcion(),
        hecho.getTitulo(),
        contribuyente,
        fecha
    ));
  }

  public List<HechoDinamico> leerHechosDinamicos() {
    return r.obtenerHechosDinamico();
  }

}
