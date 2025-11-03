package server.db;
import io.javalin.http.UploadedFile;
import server.db.AppConfig;
import server.db.S3Provider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetUrlRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import java.io.InputStream;
import java.util.UUID;


public class Bucket {
  private static Bucket instance;
  private final S3Client s3;
  private final String bucketName = AppConfig.AWS_S3_BUCKET_NAME;

  private Bucket() {
    this.s3 = S3Provider.getInstance().getS3Client();
  }


  public static Bucket getInstance() {
    if (instance == null) {
      instance = new Bucket();
    }
    return instance;
  }


  public String uploadAndGetURL(UploadedFile archivo) {
    try (InputStream is = archivo.content()) {

      String fileId = UUID.randomUUID().toString() + "-" + archivo.filename();

      PutObjectRequest request = PutObjectRequest.builder()
          .bucket(this.bucketName)
          .key(fileId) // El "path" o nombre único del archivo en S3
          .contentType(archivo.contentType()) // Ej: "image/png"
          .build();

      s3.putObject(request, RequestBody.fromInputStream(is, archivo.size()));

      return String.format("https://%s.s3.%s.amazonaws.com/%s",
          this.bucketName,
          AppConfig.AWS_REGION,
          fileId
      );

    } catch (Exception e) {
      throw new RuntimeException("Error al subir el archivo a S3", e);
    }
  }

}
