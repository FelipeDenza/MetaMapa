import consenso.Consensuador;
import consenso.FiltroConsenso;
import consenso.consensos.Absoluta;
import consenso.consensos.MayoriaSimple;
import consenso.consensos.MultiplesMenciones;
import dominio.Informacion.Fuente;
import java.util.ArrayList;
import java.util.List;
import repositorios.RepositorioConsensuados;
import repositorios.RepositorioFuente;

public class MainHechoConsensuado {

  //# Ejemplo de una línea en 'crontab' (Linux/Mac)
  //# Ejecutar a las 3:00 AM todos los días
  //0 3 * * * /usr/bin/java -cp /ruta/completa/a/tu/proyecto/target/classes MainHechoConsensuado

  public static void main(String[] args) {
      RepositorioFuente repositorioFuente = RepositorioFuente.getInstance();
      RepositorioConsensuados repositorioFiltroConsenso = RepositorioConsensuados.getInstance();

    System.out.println("Iniciando proceso de consenso global... (" + new java.util.Date() + ")");


    List<Fuente> todasLasFuentes = repositorioFuente.getAllFuentes();

    FiltroConsenso a = new Absoluta();
    FiltroConsenso ms = new MayoriaSimple();
    FiltroConsenso mm = new MultiplesMenciones();

    List<FiltroConsenso> todosLosAlgoritmos = new ArrayList<>();

    todosLosAlgoritmos.add(a);
    todosLosAlgoritmos.add(ms);
    todosLosAlgoritmos.add(mm);

    Consensuador consensuador = new Consensuador(todosLosAlgoritmos);

    consensuador.actualizarHechosConsensuados(todasLasFuentes);

    System.out.println("Proceso de consenso global finalizado.");
  }
}
