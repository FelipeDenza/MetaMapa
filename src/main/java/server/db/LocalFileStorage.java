package server.db;

import fuenteEstatica.utils.Scanner;
import fuenteEstatica.utils.ScannerCSV;
import io.javalin.http.UploadedFile;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

public class LocalFileStorage implements StorageProvider {

  // El archivo se guardará en ./local-uploads/
  private final String UPLOAD_DIR = "local-uploads";

  public LocalFileStorage() {
    // Asegurarse de que el directorio exista
    new File(UPLOAD_DIR).mkdirs();
  }

  @Override
  public String upload(UploadedFile file) {
    // Generar un nombre único
    String fileName = UUID.randomUUID().toString() + "-" + file.filename();
    Path path = Paths.get(UPLOAD_DIR, fileName);

    try (InputStream in = file.content()) {
      Files.copy(in, path, StandardCopyOption.REPLACE_EXISTING);

      return path.toAbsolutePath().toString();

    } catch (IOException e) {
      throw new RuntimeException("Error al guardar archivo local", e);
    }
  }

  @Override
  public Scanner getScanner() {
    // Usa el FileScanner que ya creamos para los tests
    return new ScannerCSV();
  }
}