package dominio;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import org.apache.commons.codec.digest.DigestUtils;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Usuario {

  @Id
  @GeneratedValue
  private Long id;
  private String hashPassorwd;
  private String nombre;
  private int edad;

  @Enumerated(EnumType.STRING) // Guarda "ADMIN" o "USER" en la BD
  @Column(name = "rol") // Opcional, para nombrar la columna
  private Rol rol;

  public Usuario() {}

  public Usuario(String nombre, String password, Rol rol, int edad) {
    super();
    this.nombre = nombre;
    this.hashPassorwd = DigestUtils.sha256Hex(password);
    this.rol = rol;
    this.edad = edad;
  }

  public Long getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public int getEdad() {
    return edad;
  }

  public Rol getRol() {
    return rol;
  }

  public String getHashPassorwd() {
    return hashPassorwd;
  }
}