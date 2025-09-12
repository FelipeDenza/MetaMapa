package repositorios;

import dominio.Informacion.Hecho;
import dominio.Informacion.HechoDinamico;
import fuenteEstatica.adaptador.AdaptadorPersonalizado;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;



public class RepositorioEstadisticas {
   @PersistenceContext
      private EntityManager em;

      // 1. Provincia con más hechos
      public List<HechoDinamico> provinciaConMasHechos() {
        String jpql = "SELECT h.ubicacion.provincia, COUNT(h) " +
            "JOIN Provincia p ON (p.id = h.provincia)" +
            "FROM HechoDinamico h " +
            "GROUP BY h.ubicacion.provincia " +
            "ORDER BY COUNT(h) DESC";

        TypedQuery<HechoDinamico> query = em.createQuery(jpql, HechoDinamico.class);
        return query.getResultList();
      }

      // 2. Categoría con más hechos
      public List<HechoDinamico> categoriaConMasHechos() {
        String jpql = "SELECT h.categoria, COUNT(h) " +
            "FROM HechoDinamico h " +
            "GROUP BY h.categoria " +
            "ORDER BY COUNT(h) DESC";
        TypedQuery<HechoDinamico> query = em.createQuery(jpql, HechoDinamico.class);
        return query.getResultList();
      }

      // 3. Provincia con más hechos de cierta categoría
      public List<HechoDinamico> provinciaConMasHechosDeCategoria(String categoria) {
        String jpql = "SELECT h.ubicacion.provincia, COUNT(h) " +
            "FROM HechoDinamico h " +
            "WHERE h.categoria = :categoria " +
            "GROUP BY h.ubicacion.provincia " +
            "ORDER BY COUNT(h) DESC";
        TypedQuery<HechoDinamico> query = em.createQuery(jpql, HechoDinamico.class);
        query.setParameter("categoria", categoria);
        return query.getResultList();
      }

      // 4. Hora del día con más hechos de cierta categoría
      public List<HechoDinamico> horaConMasHechosDeCategoria(String categoria) {
        String jpql = "SELECT FUNCTION('HOUR', h.fechaDelSuceso), COUNT(h) " +
            "FROM HechoDinamico h " +
            "WHERE h.categoria = :categoria " +
            "GROUP BY FUNCTION('HOUR', h.fechaDelSuceso) " +
            "ORDER BY COUNT(h) DESC";
        TypedQuery<HechoDinamico> query = em.createQuery(jpql, HechoDinamico.class);
        query.setParameter("categoria", categoria);
        return query.getResultList();
      }

      // 5. Solicitudes de eliminación spam
      public long cantidadSolicitudesSpam() {
        String jpql = "SELECT COUNT(s) FROM SolicitudEliminacion s WHERE s.esSpam = true";
        TypedQuery<Long> query = em.createQuery(jpql, Long.class);
        return query.getSingleResult();
      }
    }

  }
