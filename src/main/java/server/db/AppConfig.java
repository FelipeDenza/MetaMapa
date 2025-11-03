package server.db;

public class AppConfig {
  // ... (tus constantes de Railway/MySQL se quedan)

  // --- Configuración de AWS S3 ---
  public static final String AWS_ACCESS_KEY = getEnv("AWS_ACCESS_KEY", "TU_ACCESS_KEY_DE_IAM");


  public static final String AWS_SECRET_KEY = getEnv("AWS_SECRET_KEY", "TU_SECRET_KEY_DE_IAM");
  public static final String AWS_S3_BUCKET_NAME = getEnv("AWS_S3_BUCKET_NAME", "NOMBRE-DE-TU-BUCKET");
  public static final String AWS_REGION = getEnv("AWS_REGION", "us-east-1"); // La región que elegiste

  private static String getEnv(String key, String defaultValue) {
    String value = System.getenv(key);
    return (value != null) ? value : defaultValue;
  }
}