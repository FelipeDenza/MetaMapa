package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.stream.Collectors;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


public class AgregadorF {
  private static final AgregadorF instancia = new AgregadorF();
  private List<Hecho> copiasLocales = new ArrayList<>();
  private List<Fuente> fuentesProxy = new ArrayList<>(); //agregar fuentes proxy cuando se construyen
  //private String directorioRepo = "c://";

  public AgregadorF() {
    iniciarTareaProgramada();
  }

  public static AgregadorF getInstancia() {
    return instancia;
  }

  public List<Hecho> LeerDeFuentes(List<Fuente> fuentes,Concenso concenso){
    if (concenso == null){
      return fuentes.stream()
          .flatMap(f -> leerFuente(f).stream())
          .collect(Collectors.toList());
    }

    concenso.setCantidadFuentesTotales(fuentes.size());

    for (Fuente fuente : fuentes){
      concenso.agregarHechos(leerFuente(fuente), fuente);
    }

    List<Hecho> hechosConsensuados = concenso.devolverHechosConcensuados();
    concenso.liberarTabla();

    return hechosConsensuados;
  }

  private List<Hecho> leerFuente(Fuente fuente){
    if (fuente.esExterna()){
      return buscarEnLocales(fuente.getNombre());
    }

    return fuente.leerHechos();
  }

  public void iniciarTareaProgramada(){
    meterEnRepositorio();
  }

  public List<Hecho> buscarEnLocales(String nombreFuente){
    return copiasLocales.stream().filter(h->h.getProvenienteDe() == nombreFuente).toList();
  }

  public void meterEnRepositorio(){
    List<Hecho> lH = fuentesProxy.stream().map(Fuente::leerHechos).toList()
        .stream().flatMap(Collection::stream).toList();
    this.copiasLocales = lH;
  }

}
