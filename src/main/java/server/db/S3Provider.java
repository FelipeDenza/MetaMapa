package server.db;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

public class S3Provider {

  private static S3Provider instance;
  private final S3Client s3;

  // Constructor privado que crea el cliente
  private S3Provider() {
    // ... dentro de tu constructor S3Provider()

    System.out.println("--- DEBUG INICIANDO S3 ---");
    System.out.println("Access Key leída: [" + AppConfig.AWS_ACCESS_KEY + "]");
    System.out.println("Secret Key leída: [" + AppConfig.AWS_SECRET_KEY + "]");
    System.out.println("Bucket leído: [" + AppConfig.AWS_S3_BUCKET_NAME + "]");
    System.out.println("--------------------------");
    
    Region region = Region.of(AppConfig.AWS_REGION);

    AwsBasicCredentials credentials = AwsBasicCredentials.create(
        AppConfig.AWS_ACCESS_KEY,
        AppConfig.AWS_SECRET_KEY
    );

    this.s3 = S3Client.builder()
        .region(region)
        .credentialsProvider(StaticCredentialsProvider.create(credentials))
        .build();

    System.out.println("Cliente de Amazon S3 inicializado.");
  }

  // Método Singleton
  public static S3Provider getInstance() {
    if (instance == null) {
      instance = new S3Provider();
    }
    return instance;
  }

  // Getter para que los repositorios usen el cliente
  public S3Client getS3Client() {
    return this.s3;
  }
}