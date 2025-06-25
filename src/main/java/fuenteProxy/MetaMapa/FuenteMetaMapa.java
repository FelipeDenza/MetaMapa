package fuenteProxy.MetaMapa;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;

public class FuenteMetaMapa implements Fuente {
  private final ProveedorMetaMapa externo;

  public FuenteMetaMapa(ProveedorMetaMapa externo) {
    this.externo = externo;
  }

  @Override
  public List<Hecho> leerHechos() {
    return externo.getHechos();
  }
}
