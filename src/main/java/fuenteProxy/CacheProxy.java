package fuenteProxy;

import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.Transient;
import repositorios.RepositorioFuentes;

public class CacheProxy {
  private static CacheProxy instance;

  private List<Hecho> cacheMetaMapa= new ArrayList<>();

  private  List<Hecho> cacheDemo = new ArrayList<>();

  private CacheProxy(){}

  public static CacheProxy getInstance() {
    if (instance == null) {
      instance = new CacheProxy();
    }
    return instance;
  }

  public List<Hecho> retornarCacheMetaMapa(){
    return cacheMetaMapa;
  }

  public List<Hecho> retornarCacheDemo(){
    return cacheDemo;
  }


}
