package fuenteEstatica.utils;


public class Validador {

  public static boolean esNumero(String str) {
    if (str == null || str.isBlank()) return false;
    try {
      Double.parseDouble(str);
      return true;
    } catch (NumberFormatException e) {
      return false;
    }
  }
}
