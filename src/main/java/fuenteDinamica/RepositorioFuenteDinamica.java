package fuenteDinamica;

import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.List;

import dominio.Informacion.EstadoHechoDinamico;
import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;


public class RepositorioFuenteDinamica implements WithSimplePersistenceUnit {
  private RepositorioFuenteDinamica() {}

  public void agregar(HechoDinamico hechoNuevo) {
    entityManager().persist(hechoNuevo);
  }

  public List<Hecho> obtenerHechos() {
    return entityManager()
        .createQuery("from HechoDinamico h where h.estado <> :rechazado", Hecho.class)
        .setParameter("rechazado", EstadoHechoDinamico.RECHAZADO)
        .getResultList();
  }

  public List<HechoDinamico> obtenerHechosDinamico() {
    return entityManager()
        .createQuery("from HechoDinamico h where h.estado <> :rechazado", HechoDinamico.class)
        .setParameter("rechazado", EstadoHechoDinamico.RECHAZADO)
        .getResultList();
  }

  public boolean estaHecho(HechoDinamico h) {
    return entityManager().contains(h);
  }

  public List<HechoDinamico> getHechosSubidos() {
    return entityManager()
        .createQuery("from HechoDinamico", HechoDinamico.class)
        .getResultList();
  }
}







