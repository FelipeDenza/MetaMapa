package dominio.Informacion;

import agregador.AgregadorF;
import agregador.Concenso;
import dominio.Criterio.Criterio;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import repositorios.RepositorioSolicitudes;

public class Coleccion {
  private String handle;
  private String titulo;
  private String descripcion;
  private List<Fuente> fuentes;
  private List<Criterio> criteriosPertenencia;
  private RepositorioSolicitudes hechosBloqueados;
  Concenso concenso;

  public Coleccion(String handle, String titulo, String descripcion, List<Fuente> fuentes,
                   List<Criterio> criterios, RepositorioSolicitudes hechosBloqueados, Concenso concenso) {
    if (criterios == null)  throw new RuntimeException("Sin lista de criterios");
    if (!handle.matches("^[a-zA-Z0-9]+$")) throw new RuntimeException("wrong handle");

    this.handle = handle;
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.fuentes = fuentes;
    this.criteriosPertenencia = criterios;
    this.hechosBloqueados = hechosBloqueados;
    this.concenso = concenso;

  }

  public void  agregarFuente(Fuente fuente){
    fuentes.add(fuente);
  }

  public void cambiarConcenso(Concenso concensoNuevo){
    this.concenso=concensoNuevo;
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

  public Concenso getConcenso() {
    return concenso;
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
    return filtrarPorCriterio(AgregadorF.getInstancia().LeerDeFuentes(fuentes,concenso), criteriosPertenencia);
  }

  private List<Hecho> hechosIrrestricta() {
    return filtrarPorCriterio(AgregadorF.getInstancia().LeerDeFuentes(fuentes,null), criteriosPertenencia);
  }

  public List<Hecho> obtenerHechos(boolean recorrerCurado) {
    List<Hecho> hechos;

    if(recorrerCurado) {
      hechos = hechosCurado();
    } else {
      hechos = hechosIrrestricta();
    }

    if(hechosBloqueados == null) return hechos;

    List<String> bloqueados = hechosBloqueados.getTitulosBloqueados();
    return filtrarBloqueados(hechos, bloqueados);
  }

  public List<Hecho> obtenerHechosConFiltro(boolean recorrerCurado, List<Criterio> filtros) {
    return filtrarPorCriterio(this.obtenerHechos(recorrerCurado), filtros);
  }

}