package repositorios;

import consenso.FiltroConsenso;
import consenso.RegistroHechoConsenso;
import consenso.consensos.TipoConsenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.List;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;



  public class RepositorioConsensuados implements WithSimplePersistenceUnit {
    private static RepositorioConsensuados instance;

    private RepositorioConsensuados() {
    }

 public static RepositorioConsensuados getInstance() {
      if (instance == null) {
        instance = new RepositorioConsensuados();
      }
      return instance;
    }

    public void actualizarRegistros(List<RegistroHechoConsenso> registros) {

      System.out.println("Actualizando registros" + registros);
      withTransaction(() -> {
        entityManager().createQuery("DELETE FROM RegistroHechoConsenso").executeUpdate();

        for (RegistroHechoConsenso registro : registros) {
          entityManager().merge(registro);
        }
      });
    }

    public void actualizar(RegistroHechoConsenso registro) {
      withTransaction(() -> {
        entityManager().merge(registro);
      });
    }

    public RegistroHechoConsenso buscarPorId(Long id) {
      String jpql = "SELECT r FROM RegistroHechoConsenso r " +
          "LEFT JOIN FETCH r.hecho " +
          "LEFT JOIN FETCH r.mismosAtributos " +
          "LEFT JOIN FETCH r.algoritmos " +
          "WHERE r.id = :id";

      return entityManager()
          .createQuery(jpql, RegistroHechoConsenso.class)
          .setParameter("id", id)
          .getSingleResult();
    }


    public FiltroConsenso findById(Long id) {
      return entityManager().find(FiltroConsenso.class, id);
    }

    public List<Hecho> buscarTodos() {
      return entityManager()
          .createQuery("FROM Hecho", Hecho.class)
          .getResultList();
    }

    public List<Hecho> filtrarHechosExistentes(List<Hecho> hechosVirtuales, FiltroConsenso consenso) {

      List<RegistroHechoConsenso> hechosCuradosEnDB = this.buscarHechosPorAlgoritmo(consenso);

      if (hechosCuradosEnDB.isEmpty()) {

        return new ArrayList<>();
      }

      return hechosVirtuales.stream()
          .filter(hechoVirtual -> {
            return hechosCuradosEnDB.stream()
                .anyMatch(hechoCurado ->
                    hechoCurado.tieneLosMismosAtributos(hechoVirtual)
                );
          })
          .toList();
    }


    public List<RegistroHechoConsenso> buscarHechosPorAlgoritmo(FiltroConsenso algoritmo) {


      String jpql = "SELECT r FROM RegistroHechoConsenso r " +
          "JOIN r.algoritmos f " +
          "WHERE f = :algoritmo";

      List<RegistroHechoConsenso> h = entityManager()
          .createQuery(jpql, RegistroHechoConsenso.class)
          .setParameter("algoritmo", algoritmo)
          .getResultList();

      if (h.isEmpty()) {
        System.out.println("SIN HECHOS POR ALGORITMO");
        return new ArrayList<>();
      }

      return h;
    }

    public List<FiltroConsenso> findAll(){
       String hql = "FROM FiltroConsenso";
      return entityManager().createQuery(hql, FiltroConsenso.class).getResultList();
    }

}
