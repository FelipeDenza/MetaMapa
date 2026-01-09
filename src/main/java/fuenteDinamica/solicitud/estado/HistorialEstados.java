package fuenteDinamica.solicitud.estado;

import java.time.LocalDate;

public class HistorialEstados {
  private EstadoRevision estado;
  private LocalDate fechaCambio;

  public HistorialEstados(EstadoRevision estado, LocalDate fechaCambio) {
    this.estado = estado;
    this.fechaCambio = fechaCambio;
  }

  public EstadoRevision getEstado() {
    return estado;
  }
}
