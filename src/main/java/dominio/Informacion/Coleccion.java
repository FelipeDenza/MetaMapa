package dominio.Informacion;

import consenso.FiltroConsenso;
import consenso.consensos.TipoConsenso;
import dominio.Criterio.Criterio;
import fuenteProxy.CacheProxy;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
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

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_consenso") // El nombre de la columna en la tabla 'coleccion'
  private TipoConsenso consenso;



  public Coleccion() {}

  public void crear(String handle, String titulo, String descripcion, Fuente fuente,
                    List<Criterio> criterios, TipoConsenso consenso) {
    if (criterios == null) throw new RuntimeException("Sin lista de criterios");
    if (!handle.matches("^[a-zA-Z0-9]+$")) throw new RuntimeException("wrong handle");

    this.handle = handle;
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.fuente = fuente;
    this.criteriosPertenencia = criterios;
    this.consenso = consenso;
  }

  public void cambiarConcenso(TipoConsenso concensoNuevo){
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

  public TipoConsenso getConsenso() {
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
  public Long getId() {
    return id;
  }




  public List<Hecho> obtenerHechos(boolean recorrerCurado, List<String> bloqueados) {
    CacheProxy cache = CacheProxy.getInstance();


    String cacheKey = this.getId().toString() + (recorrerCurado ? "_curado" : "_crudo");
    System.out.println("recorrerCurado" + cacheKey);

    if (cache.estaEnCache(cacheKey)) {
      List<Hecho> hechosEnCache = cache.get(cacheKey);
      return filtrarBloqueados(hechosEnCache, bloqueados);
    }


    RepositorioConsensuados repositorio = RepositorioConsensuados.getInstance();
  System.out.println("Por leer fuentes ");
    List<Hecho> hechosObtenidos = fuente.leerHechos();
    System.out.println("Filtrando por criterios " + criteriosPertenencia.toString());

    List<Hecho> hechosFiltradosPorCat = filtrarPorCriterio(hechosObtenidos, criteriosPertenencia);

    List<Hecho> hechosParaCachear;

    if (recorrerCurado) {
      if (this.consenso == null || this.consenso == TipoConsenso.SIN_CONSENSO) {
        System.out.println("Sin consenso o es null" + this.consenso);
        hechosParaCachear = hechosFiltradosPorCat;
      } else {
        System.out.println("CURADO " + this.consenso);
        hechosParaCachear = repositorio.filtrarHechosExistentes(
            hechosFiltradosPorCat,
            this.consenso
        );
      }
    } else {
      hechosParaCachear = hechosFiltradosPorCat;
    }

    cache.put(cacheKey, hechosParaCachear);


    return filtrarBloqueados(hechosParaCachear, bloqueados);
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
  public void setConsenso(TipoConsenso consenso) {
    this.consenso = consenso;
  }


}