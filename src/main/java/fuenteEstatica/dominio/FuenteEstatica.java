package fuenteEstatica.dominio;

import fuenteEstatica.dominio.adaptador.AdaptadorCsv;
import fuenteEstatica.utils.ScannerCSV;
import globalDtos.HechoDto;

import java.util.List;
import java.util.Objects;

public class FuenteEstatica implements Fuente{

  private final String rutaArchivo;
  private final AdaptadorCsv adaptador;
  private final ScannerCSV scanner;

  public FuenteEstatica(String rutaArchivo, AdaptadorCsv adaptador) {
    this.rutaArchivo = rutaArchivo;
    this.adaptador = adaptador;
    this.scanner = new ScannerCSV();
  }

  public List<HechoDto> leerHechos() {

    return scanner.scannear(rutaArchivo, adaptador)
        .stream()
        .filter(Objects::nonNull)
        .toList();
  }
}

