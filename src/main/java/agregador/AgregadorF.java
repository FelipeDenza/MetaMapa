package agregador;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;


public class AgregadorF {
  private static AgregadorF instancia;
  private Concenso concenso;
  private List<Fuente> FuentesProxy; //agregar fuentes proxy cuando se construyen

  public AgregadorF() {
    this.instancia = new AgregadorF();
    //iniciarTareaPRogramada()
  }

  public static AgregadorF getInstancia() {
    return instancia;
  }

  public List<Hecho> LeerFuentes(List<Fuente> fuentes){
    return fuentes.forEach(LeerFuente);
  }

  private List<Hecho> LeerFuente(Fuente fuente){
    if (fuente.tipo() == esExterna){
      return BUSCAReNlOCALES();
    }
    return fuente.leerHechos();
  }
  public List<Hechos> BUSCAReNlOCALES(String nombreFuente){
    //leerJson
  }
  public List<Hechos> meterEnRepositorio(){
    //leerfuentes
    //escribir hechos
  }

}
