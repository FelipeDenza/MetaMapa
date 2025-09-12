package fuenteEstatica;

import dominio.Informacion.Fuente;
import fuenteEstatica.adaptador.AdaptadorCsv;
import fuenteEstatica.utils.ScannerCSV;
import dominio.Informacion.Hecho;

import java.util.List;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Transient;

@Entity
public class FuenteEstatica extends Fuente {

  @Id
  @GeneratedValue
  private Long id;

  @Column
  private final String rutaArchivo;

  @Transient
  private final AdaptadorCsv adaptador;

  @Transient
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

