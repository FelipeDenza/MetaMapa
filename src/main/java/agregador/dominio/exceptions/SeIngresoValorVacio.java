package agregador.dominio.exceptions;

public class SeIngresoValorVacio extends RuntimeException {
  public SeIngresoValorVacio() {
    super("Se ingreso un valor nulo o vacio en un campo necesario");
  }
}
