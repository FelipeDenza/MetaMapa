package fuenteEstatica.service;

import fuenteEstatica.dominio.ScannerCSV;
import globalDtos.HechoDto;
import java.util.List;

public class FuenteEstatica {
  ScannerCSV scanner = new ScannerCSV();

  public List<HechoDto> leerHechos(String rutaArchivo){
    return scanner.scannear(rutaArchivo);
  }
}
