package fuenteProxy;

import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CacheProxy {
  private static CacheProxy instance;

  private List<Hecho> cacheMetaMapa = new ArrayList<>();

  private List<Hecho> cacheDemo = new ArrayList<>();

  private final Map<String, List<Hecho>> cacheFuenteEstatica = new HashMap<>();

  private CacheProxy() {
  }

  public static CacheProxy getInstance() {
    if (instance == null) {
      instance = new CacheProxy();
    }
    return instance;
  }

  public List<Hecho> retornarCacheMetaMapa() {
    return cacheMetaMapa;
  }

  public List<Hecho> retornarCacheDemo() {
    return cacheDemo;
  }


  public boolean estaEnCache(String coleccionId) {
    return this.cacheFuenteEstatica.containsKey(coleccionId);
  }


  public List<Hecho> get(String coleccionId) {
    return this.cacheFuenteEstatica.get(coleccionId);
  }

  public void put(String coleccionId, List<Hecho> hechos) {
    this.cacheFuenteEstatica.put(coleccionId, hechos);
  }


  public void invalidar(String coleccionId) {
    this.cacheFuenteEstatica.remove(coleccionId);
  }

}
