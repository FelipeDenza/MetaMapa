package fuenteEstatica;

import dominio.Informacion.Fuente;
import fuenteEstatica.adaptador.AdaptadorCsv;
import fuenteEstatica.adaptador.AdaptadorFactory;
import fuenteEstatica.adaptador.TipoFuenteEstatica;
import fuenteEstatica.utils.ScannerCSV;
import dominio.Informacion.Hecho;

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

  public FuenteEstatica(String nombre,String rutaArchivo, TipoFuenteEstatica tipoFuenteEstatica) {
    this.rutaArchivo = rutaArchivo;
    this.tipoFuenteEstatica = tipoFuenteEstatica;
    this.setNombre(nombre);
    this.setEsExterna(false);
  }

  public String getRutaArchivo() {
    return rutaArchivo;
  }

  @Override
  public List<Hecho> leerHechos() {

    AdaptadorCsv adaptador = AdaptadorFactory.crear(tipoFuenteEstatica);

    ScannerCSV scanner = new ScannerCSV();
    System.out.println(getRutaArchivo());
    return scanner.scannear(rutaArchivo, adaptador)
        .stream()
        .filter(Objects::nonNull)
        .toList();
  }

}

