package fuenteEstatica.utils;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class FechaParser {

  private static final List<DateTimeFormatter> FORMATOS = List.of(
      DateTimeFormatter.ofPattern("yyyy-MM-dd"),
      DateTimeFormatter.ofPattern("d/M/yyyy"),
      DateTimeFormatter.ofPattern("dd/MM/yyyy")
  );

  public static LocalDateTime parsear(String fechaStr) {
    for (DateTimeFormatter f : FORMATOS) {
      try {
        return LocalDateTime.parse(fechaStr, f);
      } catch (DateTimeParseException ignored) {}
    }
    throw new RuntimeException("Formato de fecha no reconocido: " + fechaStr);
  }
}
