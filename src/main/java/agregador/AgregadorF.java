package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.Collection;
import java.util.List;


public class AgregadorF {
  private static AgregadorF instancia;
  private List<Fuente> fuentesProxy; //agregar fuentes proxy cuando se construyen
  private String directorioRepo = "c://"

  public AgregadorF() {
    this.instancia = new AgregadorF();
    //iniciarTareaPRogramada()
  }

  public static AgregadorF getInstancia() {
    return instancia;
  }

  public List<Hecho> LeerDeFuentes(List<Fuente> fuentes,Concenso concenso){
    return fuentes.stream().map(this::LeerFuente).toList()
        .stream().flatMap(Collection::stream).toList();
  }

  private List<Hecho> LeerFuente(Fuente fuente){
    if (fuente.esExterna()){
      return BUSCAReNlOCALES(fuente.getNombre());
    }
    return fuente.leerHechos();
  }
  public List<Hecho> BUSCAReNlOCALES(String nombreFuente){
    //leerJson
  }
  public void iniciarTareaPRogramada(){
    meterEnRepositorio();
  }
  public void meterEnRepositorio(){
    List<Hecho> lH = fuentesProxy.stream().map(this::LeerFuente).toList()
        .stream().flatMap(Collection::stream).toList();
    //escribir josno
  }

}
