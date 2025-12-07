package controllers;

import dominio.Informacion.Coleccion;
import Estadisticas.CalculadorEstadistico;
import Estadisticas.EstadisticaCategoria;
import Estadisticas.EstadisticaHoraPorCategoria;
import Estadisticas.EstadisticaProvinciaPorCategoria;
import Estadisticas.EstadisticaProvinciaPorColeccion;
import dominio.Informacion.Hecho;
import repositorios.RepositorioColeccion;
import repositorios.RepositorioEstadisticas;
import dominio.Rol;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import io.javalin.http.Context;

public class EstadisticasController implements WithSimplePersistenceUnit {

    // Instanciamos los repositorios
    private final RepositorioEstadisticas repoStats = RepositorioEstadisticas.getInstance();
    private final RepositorioColeccion repoColeccion = RepositorioColeccion.getInstance();

    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Map<String, Object> mostrarEstadisticas(Context ctx) {
        // 1. Inicializamos el mapa SIEMPRE al principio
        Map<String, Object> model = new HashMap<>();

        try {
            // 2. Filtros desde la URL
            Long coleccionId = ctx.queryParamAsClass("coleccionId", Long.class).getOrDefault(null);
            String categoriaSeleccionada = ctx.queryParam("categoria");

            // 3. Cargar Listas para los Selects
            List<Coleccion> todasLasColecciones = repoColeccion.buscarTodas();
            List<Map<String, Object>> coleccionesSelect = new ArrayList<>();
            for (Coleccion c : todasLasColecciones) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", c.getId());
                map.put("titulo", c.getTitulo());
                map.put("selected", coleccionId != null && c.getId().equals(coleccionId));
                coleccionesSelect.add(map);
            }
            model.put("todasLasColecciones", coleccionesSelect);

            // Categorías
            List<String> categorias = repoStats.obtenerCategoriasDisponibles();
            if (categorias.isEmpty()) categorias.add("Sin datos disponibles");

            List<Map<String, Object>> categoriasSelect = new ArrayList<>();
            for (String cat : categorias) {
                Map<String, Object> map = new HashMap<>();
                map.put("nombre", cat);
                map.put("selected", categoriaSeleccionada != null && cat.equals(categoriaSeleccionada));
                categoriasSelect.add(map);
            }
            model.put("todasLasCategorias", categoriasSelect);

            // 4. Estadísticas Globales
            var statCatGlobal = repoStats.getUltimaEstadisticaCategoria();
            model.put("statCategoriaGlobal", statCatGlobal != null ? statCatGlobal.getCategoria() : "Sin datos");
            model.put("cantidadSolicitudesSpam", repoStats.cantidadSolicitudesSpam());

            // 5. Estadísticas Filtradas (Colección)
            if (coleccionId != null) {
                var lista = repoStats.getUltimasEstadisticasProvinciaPorColeccion();
                var encontrada = lista.stream()
                        .filter(s -> s.getColeccion().getId().equals(coleccionId))
                        .findFirst().orElse(null);

                model.put("statProvinciaColeccion", encontrada != null ? encontrada.getProvincia() : "N/A");

                String nombreCol = todasLasColecciones.stream()
                        .filter(c -> c.getId().equals(coleccionId)).findFirst()
                        .map(Coleccion::getTitulo).orElse("");
                model.put("nombreColeccionSeleccionada", nombreCol);
            }

            // 6. Estadísticas Filtradas (Categoría)
            if (categoriaSeleccionada != null && !categoriaSeleccionada.isEmpty()) {
                model.put("nombreCategoriaSeleccionada", categoriaSeleccionada);

                var listaProv = repoStats.getUltimasEstadisticasProvinciaPorCategoria();
                var statProv = listaProv.stream()
                        .filter(s -> s.getCategoria().equals(categoriaSeleccionada))
                        .findFirst().orElse(null);
                model.put("statProvinciaCategoria", statProv != null ? statProv.getProvincia() : "N/A");

                var listaHora = repoStats.getUltimasEstadisticasHoraPorCategoria();
                var statHora = listaHora.stream()
                        .filter(s -> s.getCategoria().equals(categoriaSeleccionada))
                        .findFirst().orElse(null);
                model.put("statHoraCategoria", statHora != null ? statHora.getHora() : "-");
            }

            // 7. Datos de Sesión
            Rol userRol = ctx.sessionAttribute("user_rol");
            model.put("esAdmin", userRol == Rol.ADMIN);
            model.put("estaLogueado", userRol != null);

            // 8. RENDERIZADO
            // Importante: Llamamos a render para asegurar que se pinte el HTML.
            ctx.render("estadisticas.hbs", model);

        } catch (Exception e) {
            e.printStackTrace();
            // En caso de error, devolvemos un mapa vacío o con el error para no romper el return type
            model.put("error", "Ocurrió un error: " + e.getMessage());
        }

        return model; // Retornamos el mapa como pediste
    }

    // Método para el botón de recálculo manual
    public void recalcular(Context ctx) {
        System.out.println("🔄 Iniciando recálculo de estadísticas desde la web...");
        CalculadorEstadistico calculador = new CalculadorEstadistico();

        // Obtener todos los hechos
        List<Coleccion> colecciones = repoColeccion.buscarTodas();
        List<Hecho> todosLosHechos = new ArrayList<>();
        List<String> bloqueados = new ArrayList<>(); // Aquí podrías traer los bloqueados del repo de solicitudes

        for (Coleccion c : colecciones) {
            try {
                todosLosHechos.addAll(c.obtenerHechos(false, bloqueados));
            } catch (Exception e) {
                System.out.println("⚠️ Error leyendo colección " + c.getTitulo());
            }
        }

        // Calcular y guardar
        // Nota: Si ya aplicaste la corrección del LocalDateTime fuera del bucle en el Calculador, esto funcionará perfecto.
        EstadisticaCategoria estCat = calculador.actualizarEstadisticaDeCategoria(todosLosHechos);
        repoStats.guardar(estCat);

        List<EstadisticaHoraPorCategoria> estHoras = calculador.actualizarEstadisticaHoraPorCategoria(todosLosHechos);
        estHoras.forEach(repoStats::guardar);

        List<EstadisticaProvinciaPorCategoria> estProvCat = calculador.actualizarEstadisticaProvinciaPorCategoria(todosLosHechos);
        estProvCat.forEach(repoStats::guardar);

        List<EstadisticaProvinciaPorColeccion> estProvCol = calculador.actualizarEstadisticaProvinciaPorColeccion(colecciones, bloqueados);
        estProvCol.forEach(repoStats::guardar);

        System.out.println("✅ Recálculo web terminado.");
        ctx.redirect("/admin/estadisticas");
    }


public void exportar(Context ctx) {
    String tipo = ctx.queryParam("tipo"); // Ej: "global", "horarios"

    if (tipo == null) {
        ctx.status(400).result("Falta el parámetro 'tipo'");
        return;
    }

    String csvContent = "";
    String filename = "reporte.csv";

    switch (tipo) {
        case "global":
            csvContent = generarCsvGlobal();
            filename = "estadistica_categoria_top_global.csv";
            break;
        case "provincia_categoria":
            csvContent = generarCsvProvinciaPorCategoria();
            filename = "estadistica_provincias_por_categoria.csv";
            break;
        case "hora_categoria":
            csvContent = generarCsvHoraPorCategoria();
            filename = "estadistica_horarios_pico.csv";
            break;
        case "provincia_coleccion":
            csvContent = generarCsvProvinciaPorColeccion();
            filename = "estadistica_provincias_por_coleccion.csv";
            break;
        default:
            ctx.status(404).result("Tipo de reporte desconocido");
            return;
    }

    // Forzar descarga en el navegador
    ctx.contentType("text/csv");
    ctx.header("Content-Disposition", "attachment; filename=" + filename);
    ctx.result(csvContent);
}

// --- Helpers privados para generar el texto CSV ---

// -----------------------------------------------------------
    // MÉTODOS PRIVADOS PARA GENERAR EL CSV (SIN CANTIDADES)
    // -----------------------------------------------------------

    private String generarCsvGlobal() {
        EstadisticaCategoria stat = repoStats.getUltimaEstadisticaCategoria();
        StringBuilder sb = new StringBuilder();
        // Header
        sb.append("Fecha Calculo,Categoria Mas Frecuente\n");

        if (stat != null) {
            sb.append(stat.getFechaInicio().format(fmt)).append(",")
                    .append(stat.getCategoria()).append("\n");
        }
        return sb.toString();
    }

    private String generarCsvProvinciaPorCategoria() {
        List<EstadisticaProvinciaPorCategoria> lista = repoStats.getUltimasEstadisticasProvinciaPorCategoria();
        StringBuilder sb = new StringBuilder();
        // Header
        sb.append("Fecha Calculo,Categoria,Provincia Top\n");

        for (var s : lista) {
            sb.append(s.getFechaInicio().format(fmt)).append(",")
                    .append(s.getCategoria()).append(",")
                    .append(s.getProvincia()).append("\n");
        }
        return sb.toString();
    }

    private String generarCsvHoraPorCategoria() {
        List<EstadisticaHoraPorCategoria> lista = repoStats.getUltimasEstadisticasHoraPorCategoria();
        StringBuilder sb = new StringBuilder();
        // Header
        sb.append("Fecha Calculo,Categoria,Hora Pico\n");

        for (var s : lista) {
            sb.append(s.getFechaInicio().format(fmt)).append(",")
                    .append(s.getCategoria()).append(",")
                    .append(s.getHora()).append("hs\n");
        }
        return sb.toString();
    }

    private String generarCsvProvinciaPorColeccion() {
        List<EstadisticaProvinciaPorColeccion> lista = repoStats.getUltimasEstadisticasProvinciaPorColeccion();
        StringBuilder sb = new StringBuilder();
        // Header
        sb.append("Fecha Calculo,Coleccion,Provincia Top\n");

        for (var s : lista) {
            // Reemplazamos comas en el título para que no rompa el CSV
            String titulo = s.getColeccion().getTitulo().replace(",", " ");

            sb.append(s.getFechaInicio().format(fmt)).append(",")
                    .append(titulo).append(",")
                    .append(s.getProvincia()).append("\n");
        }
        return sb.toString();
    }
}