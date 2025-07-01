package fuenteProxy.MetaMapa;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.IntStream;
import org.json.JSONArray;
import org.json.JSONObject;

public class FuenteMetaMapa implements Fuente {
  private final ProveedorMetaMapa externo;

  public FuenteMetaMapa(ProveedorMetaMapa externo) {
    this.externo = externo;
  }

  @Override
  public List<Hecho> leerHechos() {
    String jsonStr = externo.getHechos();
    JSONArray arrayJson = new JSONArray(jsonStr);

    return IntStream.range(0, arrayJson.length())
        .mapToObj(i -> {
          JSONObject obj = arrayJson.getJSONObject(i);
          return jsonAHecho(obj);
        })
        .toList();
  }

  private Hecho jsonAHecho(JSONObject obj) {
    LocalDate fecha = LocalDate.parse(obj.getString("fecha"));
    Ubicacion ubicacion = new Ubicacion(obj.getInt("longitud"), obj.getInt("latitud"));
    return new Hecho (fecha, ubicacion, obj.getString("categoria"), obj.getString("descripcion"), obj.getString("titulo"));
  }
}


