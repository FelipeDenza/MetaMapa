package server.db;

import fuenteEstatica.utils.Scanner;
import io.javalin.http.UploadedFile;

public interface StorageProvider {
  /**
   * Sube un archivo.
   * @param file El archivo recibido por Javalin.
   * @return El path (o URL) donde se guardó el archivo.
   */
  String upload(UploadedFile file);

  /**
   * Devuelve el Scanner (lector) correcto para este tipo de almacenamiento.
   * S3 usa un S3Scanner, Local usa un FileScanner.
   */
  Scanner getScanner();
}
