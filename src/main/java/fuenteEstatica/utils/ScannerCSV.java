package fuenteEstatica.utils;

import au.com.bytecode.opencsv.CSVReader;
import fuenteEstatica.adaptador.AdaptadorCsv;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import dominio.Informacion.Hecho;
import java.util.Map;
import server.db.S3Provider;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;


public class ScannerCSV implements Scanner{


  public List<Hecho> scannear(String rutaArchivo, AdaptadorCsv adaptador) {
    List<Hecho> hechos = new ArrayList<>();

    // Usamos try-with-resources. CSVReader también cerrará el 'abrirArchivo'
    try (CSVReader reader = new CSVReader(abrirArchivo(rutaArchivo), adaptador.separador())) {
      String[] headers = reader.readNext();
      String[] fila;
      while ((fila = reader.readNext()) != null) {
        Map<String, String> datos = new HashMap<>();
        for (int i = 0; i < headers.length && i < fila.length; i++) {
          datos.put(headers[i].trim().toLowerCase(), fila[i].trim());
        }
        Hecho hechoACargar = adaptador.adaptar(datos);
        if (hechoACargar != null) {
          hechos.add(hechoACargar);
        }
      }
    } catch (Exception e) { // Capturamos IOException, CsvException, etc.
      throw new RuntimeException("Error leyendo CSV", e);
    }

    return hechos;
  }

  public ScannerCSV() {}


  private Reader abrirArchivo(String pathCsv) {
    try {
      // 1. Creamos el FileReader (especificando UTF-8)
      FileReader fileReader = new FileReader(pathCsv,StandardCharsets.ISO_8859_1);

      // 2. Lo envolvemos en un BufferedReader (¡ESTA ES LA OPTIMIZACIÓN!)
      return new BufferedReader(fileReader);

    } catch (FileNotFoundException fileNotFoundException) {
      throw new RuntimeException("Error al abrir el archivo (no encontrado): " + pathCsv, fileNotFoundException);
    } catch (IOException e) {
      // Capturamos el error de Charset (aunque es raro)
      throw new RuntimeException("Error de I/O al abrir el archivo: " + pathCsv, e);
    }
  }
}