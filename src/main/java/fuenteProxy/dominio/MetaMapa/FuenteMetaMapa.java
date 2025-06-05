package fuenteProxy.dominio.MetaMapa;

import fuenteProxy.dominio.Fuente;
import globalDtos.HechoDto;

import java.util.List;

public class FuenteMetaMapa implements Fuente {
  private final ProveedorMetaMapa externo;

  public FuenteMetaMapa(ProveedorMetaMapa externo) {
    this.externo = externo;
  }

  @Override
  public List<HechoDto> leerHechos() {
    return externo.obtenerHechos();
  }
}
