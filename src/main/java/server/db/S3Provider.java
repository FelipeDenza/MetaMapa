package server.db;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

public class S3Provider {

  private static  S3Provider instance;
  private final S3Client s3;

  private S3Provider() {


    Region region = Region.of(AppConfig.AWS_REGION);

    AwsBasicCredentials credentials = AwsBasicCredentials.create(
        AppConfig.AWS_ACCESS_KEY,
        AppConfig.AWS_SECRET_KEY
    );

    this.s3 = S3Client.builder()
        .region(region)
        .credentialsProvider(StaticCredentialsProvider.create(credentials))
        .build();

  }

  public static S3Provider getInstance() {
    if (instance == null) {
      instance = new S3Provider();
    }
    return instance;
  }

  public S3Client getS3Client() {
    return this.s3;
  }
}