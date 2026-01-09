package MainEjecutables;

import fuenteProxy.demo.FuenteDemo;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import repositorios.RepositorioFuente;

public class MainRepositorioFDemo {

  public static void main(String[] args) {
    System.out.println("-----------------------------------------------------");
    System.out.println("⏰ INICIO CHECKEO: " + LocalDateTime.now());

    List<FuenteDemo> fuentesDemo = RepositorioFuente.getInstance().getAllFuentesDemo();

    for (FuenteDemo demo : fuentesDemo) {
      try {
        // 1. Verificar si pasó 1 hora
        if (debeActualizarse(demo)) {
          System.out.println(">> ⏳ Hora cumplida para: " + demo.getNombre() + ". Actualizando...");

          demo.actualizarHechos();
          RepositorioFuente.getInstance().guardar(demo);

          System.out.println("✅ Éxito actualizando " + demo.getNombre());
        } else {
          System.out.println("zzz Todavía no toca actualizar: " + demo.getNombre());
        }

      } catch (Exception e) {
        System.err.println("❌ ERROR procesando fuente: " + demo.getNombre());
        e.printStackTrace();
      }
    }

    System.out.println("🏁 FIN CHECKEO");
    System.out.println("-----------------------------------------------------");
    System.exit(0);
  }



  private static boolean debeActualizarse(FuenteDemo fuente) {
    LocalDateTime ultima = fuente.getUltimaConsulta();

    // Si nunca se actualizó (es nueva), toca actualizar YA.
    if (ultima == null) {
      return true;
    }

    // Calculamos la diferencia en minutos u horas
    long minutosPasados = ChronoUnit.MINUTES.between(ultima, LocalDateTime.now());

    // Si pasaron 60 minutos o más, devuelve TRUE
    return minutosPasados >= 60;
  }

}