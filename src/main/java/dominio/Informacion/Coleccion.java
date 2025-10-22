package dominio.Informacion;

import consenso.FiltroConsenso;
import dominio.Criterio.Criterio;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import repositorios.RepositorioConsensuados;
import repositorios.RepositorioSolicitudes;


@Entity
public class Coleccion {

  @Id
  @GeneratedValue
  private Long id;

  @Column
  private String handle;

  @Column
  private String titulo;

  @Column
  private String descripcion;

  @ManyToOne
  private Fuente fuente;

  @ManyToMany
  private List<Criterio> criteriosPertenencia;

  @ManyToOne
  private FiltroConsenso consenso;

  public Coleccion() {}

  public void crear(String handle, String titulo, String descripcion, Fuente fuente,
                    List<Criterio> criterios, FiltroConsenso consenso) {
    if (criterios == null) throw new RuntimeException("Sin lista de criterios");
    if (!handle.matches("^[a-zA-Z0-9]+$")) throw new RuntimeException("wrong handle");

    this.handle = handle;
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.fuente = fuente;
    this.criteriosPertenencia = criterios;
    this.consenso = consenso;
  }

  public void cambiarConcenso(FiltroConsenso concensoNuevo){
    this.consenso = concensoNuevo;
  }

  public String getHandle() {
    return this.handle;
  }

  public String getTitulo() {
    return this.titulo;
  }

  public String getDescripcion() {
    return this.descripcion;
  }

  public FiltroConsenso getConsenso() {
    return consenso;
  }

  private List<Hecho> filtrarPorCriterio(List<Hecho> listaHechos, List<Criterio> criterios) {
    if(criterios.isEmpty()) return listaHechos;
    return listaHechos.stream()
        .filter(h -> criterios.stream().allMatch(c -> c.aplica(h))).toList();
  }

  private List<Hecho> filtrarBloqueados(List<Hecho> listaHechos, List<String> bloqueados) {
    if (bloqueados == null || bloqueados.isEmpty()) return listaHechos;

    return listaHechos.stream()
        .filter(h -> !bloqueados.contains(h.getTitulo()))
        .toList();

  }

  private List<Hecho> hechosCurado() {
    RepositorioConsensuados repositorio = new RepositorioConsensuados();
    return consenso.devolverHechosConsensuados(fuente, repositorio);
  }



  private List<Hecho> hechosIrrestricta() {
    return filtrarPorCriterio(fuente.leerHechos(), criteriosPertenencia);
  }

  public List<Hecho> obtenerHechos(boolean recorrerCurado) {
    List<Hecho> hechos;
    RepositorioSolicitudes repoSolicitudes = RepositorioSolicitudes.getInstance();

    if(recorrerCurado) {
      hechos = hechosCurado();
    } else {
      hechos = hechosIrrestricta();
    }

    if(repoSolicitudes == null) return hechos;

    List<String> bloqueados = repoSolicitudes.getTitulosBloqueados();

    return filtrarPorCriterio( filtrarBloqueados(hechos, bloqueados), this.criteriosPertenencia);
  }

  public List<Hecho> obtenerHechosConFiltro(boolean recorrerCurado, List<Criterio> filtros) {
    return filtrarPorCriterio(this.obtenerHechos(recorrerCurado), filtros);
  }

}