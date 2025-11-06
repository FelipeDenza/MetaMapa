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
import server.db.S3Provider;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;

public class ScannerS3 implements Scanner {


  @Override
  public List<Hecho> scannear(String rutaArchivoS3, AdaptadorCsv adaptador) {
    List<Hecho> hechos = new ArrayList<>();


    try (Reader reader = abrirStreamS3(rutaArchivoS3);
         CSVReader csvReader = new CSVReader(reader, adaptador.separador())) {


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
    } catch (Exception e) { // Captura IOException, CsvException, etc.
      throw new RuntimeException("Error leyendo CSV desde S3", e);
    }

    return hechos;
  }

  private Reader abrirStreamS3(String rutaArchivoUrl) {
    try {
      S3Provider s3 = S3Provider.getInstance();

      URL url = new URL(rutaArchivoUrl);
      String bucketName = url.getHost().split("\\.")[0];
      String key = url.getPath().substring(1);

      GetObjectRequest getObjectRequest = GetObjectRequest.builder()
          .bucket(bucketName)
          .key(key)
          .build();

      InputStream s3ObjectStream = s3.getS3Client().getObject(getObjectRequest);


      return new BufferedReader(
          new InputStreamReader(s3ObjectStream, StandardCharsets.UTF_8)
      );

    } catch (Exception e) {
      System.err.println("---------------------------------");
      System.err.println("¡¡¡ERROR FATAL ABRIENDO S3!!!");
      System.err.println("URL que falló: " + rutaArchivoUrl);
      System.err.println("Excepción: " + e.getClass().getSimpleName());

      // Imprimí el "stack trace" completo. Esto te dirá
      // si es un 'Access Denied', 'NoSuchKey', 'MalformedURLException', etc.
      e.printStackTrace();

      System.err.println("---------------------------------");

      throw new RuntimeException("Error al abrir el archivo desde S3: " + e.getMessage(), e);
    }
  }
}
