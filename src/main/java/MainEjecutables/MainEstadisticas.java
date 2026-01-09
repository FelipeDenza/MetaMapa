package MainEjecutables;

import Estadisticas.CalculadorEstadistico;
import Estadisticas.EstadisticaCategoria;
import Estadisticas.EstadisticaHoraPorCategoria;
import Estadisticas.EstadisticaProvinciaPorCategoria;
import Estadisticas.EstadisticaProvinciaPorColeccion;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Hecho;
import dominio.Solicitud.SolicitudEliminacion;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.ArrayList;
import java.util.List;
import repositorios.RepositorioColeccion;
import repositorios.RepositorioEstadisticas;
import repositorios.RepositorioSolicitudes;

public class MainEstadisticas implements WithSimplePersistenceUnit {

    public static void main(String[] args) {
        System.out.println("🚀 Iniciando Main Estadísticas (Modo Seguro)...");
        new MainEstadisticas().ejecutar();
    }

    public void ejecutar() {
        withTransaction(() -> {
            // 1. Instanciar Repositorios
            RepositorioColeccion repoColeccion = RepositorioColeccion.getInstance();
            RepositorioEstadisticas repoEstadistica = RepositorioEstadisticas.getInstance();
            RepositorioSolicitudes repoSolicitudes = RepositorioSolicitudes.getInstance();

            // 2. Obtener bloqueados
            List<SolicitudEliminacion> solicitudes = repoSolicitudes.getTitulosBloqueados();
            List<String> bloqueados = solicitudes.stream().map(SolicitudEliminacion::getTituloHecho).toList();

            // 3. Obtener Colecciones
            List<Coleccion> todasLasColecciones = repoColeccion.buscarTodas();

            // Listas para guardar lo que SÍ sirve
            List<Hecho> todosLosHechos = new ArrayList<>();
            List<Coleccion> coleccionesSanas = new ArrayList<>(); // <--- AQUÍ GUARDAMOS LAS QUE FUNCIONAN

            System.out.println("📂 Colecciones encontradas en BD: " + todasLasColecciones.size());

            for (Coleccion c : todasLasColecciones) {
                try {
                    System.out.print("   -> Leyendo '" + c.getTitulo() + "'... ");

                    // Intentamos leer. Si falla, salta al catch y NO se agrega a la lista sana
                    List<Hecho> hechos = c.obtenerHechos(false, bloqueados);

                    todosLosHechos.addAll(hechos);
                    coleccionesSanas.add(c); // <--- ¡ÉXITO! La agregamos a la lista segura

                    System.out.println("OK (" + hechos.size() + " hechos)");

                } catch (Exception e) {
                    // Si falla, solo avisamos. NO la agregamos a coleccionesSanas.
                    System.out.println("⚠️ SALTEADO: El archivo no existe o está dañado.");
                }
            }

            System.out.println("\n📊 Total hechos válidos: " + todosLosHechos.size());
            System.out.println("✅ Colecciones procesables: " + coleccionesSanas.size() + " de " + todasLasColecciones.size());

            if (todosLosHechos.isEmpty()) {
                System.out.println("❌ No hay hechos para calcular. Finalizando.");
                return;
            }

            // 4. Calcular y Guardar
            CalculadorEstadistico calculador = new CalculadorEstadistico();

            System.out.println("🔄 Calculando y guardando...");

            // Globales
            repoEstadistica.guardar(calculador.actualizarEstadisticaDeCategoria(todosLosHechos));
            calculador.actualizarEstadisticaProvinciaPorCategoria(todosLosHechos).forEach(repoEstadistica::guardar);
            calculador.actualizarEstadisticaHoraPorCategoria(todosLosHechos).forEach(repoEstadistica::guardar);

            // Por Colección (AQUÍ ESTABA EL ERROR)
            // Ahora pasamos 'coleccionesSanas' en lugar de todas. Así no vuelve a intentar leer la rota.
            calculador.actualizarEstadisticaProvinciaPorColeccion(coleccionesSanas, bloqueados).forEach(repoEstadistica::guardar);

            System.out.println("✅ ¡Estadísticas guardadas con éxito! (Commit realizado)");
        });
    }
}