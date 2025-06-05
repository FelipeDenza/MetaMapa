package fuenteEstatica.utils;


import java.util.List;

public class Validador {

  public static boolean esNumero(String str) {
    if (str == null || str.isBlank()) return false;

    // Normalizar coma decimal a punto
    String normalizado = str.replace(",", ".");

    try {
      Double.parseDouble(normalizado);
      return true;
    } catch (NumberFormatException e) {
      return false;
    }
  }

  public static double parsearDoubleSeguro(String str) {
    if (str == null || str.isBlank()) throw new IllegalArgumentException("String nulo o vacío");
    try {
      return Double.parseDouble(str.replace(",", ".").trim());
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("No se pudo parsear a double: " + str);
    }
  }

  public static boolean separadoresValidos(char separador){
    return List.of(',', ';').contains(separador);
  }


}
