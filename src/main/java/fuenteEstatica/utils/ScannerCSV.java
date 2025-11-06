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
    } catch (IOException e) {
      throw new RuntimeException("Error leyendo CSV", e);
    }

    return hechos;
  }

  public ScannerCSV() {}

  private FileReader abrirArchivo(String pathCsv) {
    try {
      FileReader file = new FileReader(pathCsv);
      return file;
    } catch (FileNotFoundException fileNotFoundException) {
      throw new RuntimeException("Error al abrir el archivo " + fileNotFoundException.getMessage());
    }
  }
}