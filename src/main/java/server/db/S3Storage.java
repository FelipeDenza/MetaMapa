package server.db;

import fuenteEstatica.utils.Scanner;
import fuenteEstatica.utils.ScannerS3;
import io.javalin.http.UploadedFile;

public class S3Storage implements StorageProvider {
  @Override
  public String upload(UploadedFile file) {
    // Llama a tu Singleton (asumo que se llama S3Provider)
    return Bucket.getInstance().uploadAndGetURL(file);
  }

  @Override
  public Scanner getScanner() {
    // Usa el S3Scanner que ya creamos
    return new ScannerS3();
  }
}
