package fuenteEstatica;

import dominio.Informacion.Fuente;
import fuenteEstatica.adaptador.AdaptadorCsv;
import fuenteEstatica.utils.ScannerCSV;
import dominio.Informacion.Hecho;

import java.util.List;
import java.util.Objects;

public class FuenteEstatica extends Fuente {
  private final String rutaArchivo;
  private final AdaptadorCsv adaptador;
  private final ScannerCSV scanner;

  public FuenteEstatica(String nombre,String rutaArchivo, AdaptadorCsv adaptador) {
    this.rutaArchivo = rutaArchivo;
    this.adaptador = adaptador;
    this.scanner = new ScannerCSV();
    this.setNombre(nombre);
    this.setEsExterna(false);
  }

  @Override
  public List<Hecho> leerHechos() {

    return scanner.scannear(rutaArchivo, adaptador)
        .stream()
        .filter(Objects::nonNull)
        .toList();
  }
}

