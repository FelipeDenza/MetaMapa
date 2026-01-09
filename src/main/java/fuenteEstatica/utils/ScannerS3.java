package fuenteEstatica.utils;

import au.com.bytecode.opencsv.CSVReader;
import dominio.Informacion.Hecho;
import fuenteEstatica.adaptador.AdaptadorCsv;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScannerS3 implements Scanner {

  @Override
  public List<Hecho> scannear(String rutaArchivoUrl, AdaptadorCsv adaptador) {
    List<Hecho> hechos = new ArrayList<>();

    try (
        Reader reader = abrirStreamDesdeUrl(rutaArchivoUrl);
        CSVReader csvReader = new CSVReader(reader, adaptador.separador())
    ) {

      String[] headers = csvReader.readNext();
      String[] fila;

      while ((fila = csvReader.readNext()) != null) {
        Map<String, String> datos = new HashMap<>();

        for (int i = 0; i < headers.length && i < fila.length; i++) {
          datos.put(headers[i].trim().toLowerCase(), fila[i].trim());
        }

        Hecho hechoACargar = adaptador.adaptar(datos);

        if (hechoACargar != null) {
          hechos.add(hechoACargar);
        }
      }

    } catch (Exception e) {
      throw new RuntimeException("Error leyendo CSV desde Supabase (bucket metamapa)", e);
    }

    return hechos;
  }

  private Reader abrirStreamDesdeUrl(String rutaArchivoUrl) {
    try {
      URL url = new URL(rutaArchivoUrl);
      InputStream inputStream = url.openStream();

      return new BufferedReader(
          new InputStreamReader(inputStream, StandardCharsets.ISO_8859_1)
      );
    } catch (Exception e) {
      System.err.println("---------------------------------");
      System.err.println("ERROR ABRIENDO ARCHIVO DESDE URL");
      System.err.println("Bucket: metamapa");
      System.err.println("URL: " + rutaArchivoUrl);
      e.printStackTrace();
      System.err.println("---------------------------------");

      throw new RuntimeException("No se pudo abrir el archivo desde la URL pública", e);
    }
  }
}
