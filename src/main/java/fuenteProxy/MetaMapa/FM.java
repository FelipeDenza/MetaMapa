package fuenteProxy.MetaMapa;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.ws.rs.client.Client;

@Entity
public class FM {

  @Id
  @GeneratedValue
  private Long id;

  @Column
  private String nombre;

  @Column
  private String baseUrl;


  protected FM() {}

  public FM(String nombre, String baseUrl) {
    this.nombre = nombre;
    this.baseUrl = baseUrl;
  }

  public String getBaseUrl() {
    return baseUrl;
  }
}

//public class FuenteMetaMapa extends Fuente {
//  private final FM fm;
//  private final Client http;
//  private final List<Hecho> copiasLocales = new ArrayList<>();
//
//  public FuenteMetaMapa(FM fm, Client http) {
//    this.fm = fm;
//    this.http = http;
//  }
//}
