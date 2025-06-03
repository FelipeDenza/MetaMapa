package dominio.Informacion;

import au.com.bytecode.opencsv.CSVReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class FuenteEstaticaIncendios extends FuenteEstatica {

  public FuenteEstaticaIncendios(String rutaArchivo) {
    super(rutaArchivo);
  }

  @Override
  public List<Hecho> leerHechos() {
    List<Hecho> hechos = new ArrayList<>();
    /*
     * ToDo
     */
    return hechos;
  }

}
