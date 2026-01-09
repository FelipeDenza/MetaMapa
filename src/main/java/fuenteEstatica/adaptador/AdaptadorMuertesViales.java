package fuenteEstatica.adaptador;

import fuenteEstatica.utils.FechaParser;
import fuenteEstatica.utils.Validador;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime; // <--- 1. IMPORTAR ESTO
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class AdaptadorMuertesViales implements AdaptadorCsv {

    // Formateador para la hora (ej: 14:30:00)
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("H:m:s");

    @Override
    public char separador() {
        return ';';
    }

    @Override
    public Hecho adaptar(Map<String, String> fila) {
        try {
            String latStr = fila.get("latitud");
            String lonStr = fila.get("longitud");
            String fechaStr = fila.get("fecha_hecho");

            // 2. LEER LA COLUMNA HORA (Antes no la leías)
            String horaStr = fila.get("hora_hecho");

            if (!Validador.esNumero(latStr) || !Validador.esNumero(lonStr) || fechaStr == null || fechaStr.isBlank()) {
                return null;
            }

            String provincia = fila.getOrDefault("provincia_nombre", "desconocido").trim().toLowerCase();
            String id_hecho = fila.getOrDefault("id_hecho", "desconocido").trim().toLowerCase();
            String registroInvolucrado = fila.getOrDefault("tipo_persona_id", "desconocido").trim().toLowerCase();
            String titulo = "Muerte en " + provincia + ", identificador: " + id_hecho;
            String descripcion = "Persona involucrada: " + registroInvolucrado;
            String categoria = fila.getOrDefault("modo_produccion_hecho", "Otro").trim().toLowerCase();

            double lat = Double.parseDouble(latStr.trim());
            double lon = Double.parseDouble(lonStr.trim());

            LocalDate fecha = FechaParser.parsear(fechaStr.trim());

            // 3. PROCESAR LA HORA
            LocalTime hora = LocalTime.MIDNIGHT; // Por defecto 00:00

            if (horaStr != null && !horaStr.isBlank()) {
                try {
                    // Intentamos leer la hora real del CSV
                    hora = LocalTime.parse(horaStr.trim(), timeFormatter);
                } catch (Exception e) {
                    // Si falla el formato, ignoramos y queda 00:00
                }
            }

            // 4. CREAR LA FECHA CON HORA (Aquí estaba el error de atStartOfDay)
            LocalDateTime fechaHecho = LocalDateTime.of(fecha, hora);

            return new Hecho(fechaHecho, new Ubicacion(lon, lat, provincia), categoria, descripcion, titulo);

        } catch (Exception e) {
            // Es mejor retornar null para saltar la fila mala en vez de romper todo el proceso
            return null;
        }
    }
}