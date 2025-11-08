package dominio.Informacion;

import consenso.FiltroConsenso;
import dominio.Criterio.Criterio;
import fuenteProxy.CacheProxy;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;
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

  @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
  @JoinColumn(name = "fuente_id")
  private Fuente fuente;

  @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
  @JoinTable(
      name = "Coleccion_Criterio",
      joinColumns = @JoinColumn(name = "Coleccion_id"),
      inverseJoinColumns = @JoinColumn(name = "criteriosPertenencia_id")
  )
  private List<Criterio> criteriosPertenencia;

  @ManyToOne(cascade = CascadeType.ALL)
  @JoinColumn(name = "consenso_id")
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
  public Fuente getFuente() {
    return this.fuente;
  }

  public List<Criterio> getCriteriosPertenencia() {
    return this.criteriosPertenencia;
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

  private List<Hecho> hechosCurado(RepositorioConsensuados repositorio) {

    return null;
  }


  private List<Hecho> hechosIrrestricta() {
    return filtrarPorCriterio(fuente.leerHechos(), criteriosPertenencia);
  }

  public Long getId() {
    return id;
  }

  public List<Hecho> obtenerHechos(boolean recorrerCurado, List<String> bloqueados, RepositorioConsensuados repositorio ) {
    CacheProxy cache = CacheProxy.getInstance();

    if (cache.estaEnCache(this.getId())) {

      return filtrarBloqueados(cache.get(this.getId()), bloqueados);
    }
    List<Hecho> hechos;

    if(recorrerCurado) {
      hechos = hechosCurado(repositorio);
    } else {
      hechos = fuente.leerHechos();
    }


    List<Hecho> hechosFiltradosPorCat = filtrarPorCriterio(hechos, criteriosPertenencia);

    List<Hecho> hechosFiltradosFinal;
    if(bloqueados.isEmpty()) {
      hechosFiltradosFinal = hechosFiltradosPorCat;
    } else {
      hechosFiltradosFinal = filtrarBloqueados(hechosFiltradosPorCat, bloqueados);
    }

    cache.put(this.getId(), hechosFiltradosFinal);

    return hechosFiltradosFinal;
  }



  public List<Hecho> obtenerPagina(List<Hecho> hechosCompletos, int pagina, int tamanioPagina) {

    long offset = (long) (pagina - 1) * tamanioPagina;
    return hechosCompletos.stream()
        .skip(offset)
        .limit(tamanioPagina)
        .toList();
  }

  public void setFuente(Fuente fuente) {
    this.fuente = fuente;
  }
  public void setConsenso(FiltroConsenso consenso) {
    this.consenso = consenso;
  }


}