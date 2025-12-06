package controllers;

import dominio.Informacion.Coleccion;
import repositorios.RepositorioColeccion;
import repositorios.RepositorioEstadisticas;
import dominio.Rol;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import io.javalin.http.Context;

public class EstadisticasController implements WithSimplePersistenceUnit {

    // Instanciamos los repositorios
    private final RepositorioEstadisticas repoStats = RepositorioEstadisticas.getInstance();
    private final RepositorioColeccion repoColeccion = RepositorioColeccion.getInstance();

    public Map<String, Object> mostrarEstadisticas(Context ctx) {
        Map<String, Object> model = new HashMap<>();

        // 1. OBTENER PARÁMETROS DEL FILTRO (Desde la URL)
        Long coleccionId = ctx.queryParamAsClass("coleccionId", Long.class).getOrDefault(null);
        String categoriaSeleccionada = ctx.queryParam("categoria");

        // -----------------------------------------------------
        // 2. PREPARAR LISTAS PARA LOS SELECTORES (DROPDOWNS)
        // -----------------------------------------------------

        // A. Colecciones: Convertimos a Map para manejar el "selected"
        List<Coleccion> todasLasColecciones = repoColeccion.buscarTodas();
        List<Map<String, Object>> coleccionesParaSelect = new ArrayList<>();

        for (Coleccion c : todasLasColecciones) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", c.getId());
            map.put("titulo", c.getTitulo());
            // Marcamos como seleccionada si coincide con el parámetro
            map.put("selected", coleccionId != null && c.getId().equals(coleccionId));
            coleccionesParaSelect.add(map);
        }
        model.put("todasLasColecciones", coleccionesParaSelect);

        // B. Categorías: Lista hardcodeada (o podrías traerla de DB si tuvieras tabla)
        // Esto arregla el problema de visualización en el select
        List<String> categorias = List.of("Robo", "Accidente", "Infraestructura", "Meteorología", "Otros");
        List<Map<String, Object>> categoriasParaSelect = new ArrayList<>();

        for (String cat : categorias) {
            Map<String, Object> map = new HashMap<>();
            map.put("nombre", cat); // Usamos "nombre" para que el hbs lo lea limpio
            map.put("selected", categoriaSeleccionada != null && cat.equals(categoriaSeleccionada));
            categoriasParaSelect.add(map);
        }
        model.put("todasLasCategorias", categoriasParaSelect);


        // -----------------------------------------------------
        // 3. OBTENER ESTADÍSTICAS GLOBALES (Siempre visibles)
        // -----------------------------------------------------
        var statCatGlobal = repoStats.getUltimaEstadisticaCategoria();
        model.put("statCategoriaGlobal", statCatGlobal != null ? statCatGlobal.toString() : "Sin datos");

        var cantidadSpam = repoStats.cantidadSolicitudesSpam();
        model.put("cantidadSolicitudesSpam", cantidadSpam);


        // -----------------------------------------------------
        // 4. OBTENER ESTADÍSTICAS FILTRADAS POR COLECCIÓN
        // -----------------------------------------------------
        if (coleccionId != null) {
            // Traemos la lista completa del repo
            var listaStatsColeccion = repoStats.getUltimasEstadisticasProvinciaPorColeccion();

            // Filtramos en memoria buscando la que coincida con el ID seleccionado
            var statEncontrada = listaStatsColeccion.stream()
                    .filter(stat -> stat.getColeccion().getId().equals(coleccionId))
                    .findFirst()
                    .orElse(null);

            model.put("statProvinciaColeccion", statEncontrada != null ? statEncontrada.toString() : "N/A");

            // Buscamos el nombre de la colección para mostrarlo en la tarjeta ("En: Muertes Viales")
            String nombreCol = todasLasColecciones.stream()
                    .filter(c -> c.getId().equals(coleccionId))
                    .findFirst()
                    .map(Coleccion::getTitulo)
                    .orElse("");
            model.put("nombreColeccionSeleccionada", nombreCol);
        }


        // -----------------------------------------------------
        // 5. OBTENER ESTADÍSTICAS FILTRADAS POR CATEGORÍA
        // -----------------------------------------------------
        if (categoriaSeleccionada != null && !categoriaSeleccionada.isEmpty()) {
            model.put("nombreCategoriaSeleccionada", categoriaSeleccionada);

            // A. Provincia Top por Categoría
            var listaProvPorCat = repoStats.getUltimasEstadisticasProvinciaPorCategoria();
            var statProvCat = listaProvPorCat.stream()
                    .filter(stat -> stat.getCategoria().equals(categoriaSeleccionada))
                    .findFirst()
                    .orElse(null);

            model.put("statProvinciaCategoria", statProvCat != null ? statProvCat.getProvincia() : "N/A");

            // B. Hora Pico por Categoría
            var listaHoraPorCat = repoStats.getUltimasEstadisticasHoraPorCategoria();
            var statHoraCat = listaHoraPorCat.stream()
                    .filter(stat -> stat.getCategoria().equals(categoriaSeleccionada))
                    .findFirst()
                    .orElse(null);

            model.put("statHoraCategoria", statHoraCat != null ? statHoraCat.getHora() : "-");
        }

        // -----------------------------------------------------
        // 6. DATOS DE SESIÓN Y ROL
        // -----------------------------------------------------
        Rol userRol = ctx.sessionAttribute("user_rol");
        model.put("esAdmin", userRol == Rol.ADMIN);
        model.put("estaLogueado", userRol != null);

        return model;
    }
}