package dominio.contribuyentePreg;

import java.time.LocalDateTime;

public class ContribuyenteIdentificado extends Contribuyente {
  private final String nombre;
  private final Integer edad;
  private final LocalDateTime fechaAlta;

  public ContribuyenteIdentificado(String nombre, Integer edad) {
    this.nombre = nombre;
    this.edad = edad;
    this.fechaAlta = LocalDateTime.now();
  }

  @Override
  public boolean puedeEditar() {
    return true;
  }

  public String getNombre() {
    return nombre;
  }

  public Integer getEdad() {
    return edad;
  }
}
