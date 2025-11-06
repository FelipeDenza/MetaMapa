package fuenteEstatica;

import dominio.Informacion.Fuente;
import fuenteEstatica.adaptador.AdaptadorCsv;
import fuenteEstatica.adaptador.AdaptadorFactory;
import fuenteEstatica.adaptador.TipoFuenteEstatica;
import fuenteEstatica.utils.Scanner;
import fuenteEstatica.utils.ScannerCSV;
import dominio.Informacion.Hecho;

import fuenteEstatica.utils.ScannerS3;
import java.util.List;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Transient;

@Entity
public class FuenteEstatica extends Fuente {

  @Column
  private String rutaArchivo;

  @Enumerated(EnumType.STRING)
  private TipoFuenteEstatica tipoFuenteEstatica;



  public FuenteEstatica() {}

  public FuenteEstatica(String nombre,String rutaArchivo, TipoFuenteEstatica tipoFuenteEstatica, Scanner scanner) {
    this.rutaArchivo = rutaArchivo;
    this.tipoFuenteEstatica = tipoFuenteEstatica;
    this.setNombre(nombre);
    this.setEsExterna(false);


  }

  public String getRutaArchivo() {
    return rutaArchivo;
  }

//  public void setScanner(Scanner scanner) {
//    this.scanner = scanner;
//  }

  @Override
  public List<Hecho> leerHechos() {

    AdaptadorCsv adaptador = AdaptadorFactory.crear(tipoFuenteEstatica);

     Scanner scanner;

    if (this.rutaArchivo != null && this.rutaArchivo.startsWith("http")) {
      scanner = new ScannerS3();
    } else {
      scanner =  new ScannerCSV();
    }

    return scanner.scannear(rutaArchivo, adaptador)
        .stream()
        .filter(Objects::nonNull)
        .toList();
  }

}

