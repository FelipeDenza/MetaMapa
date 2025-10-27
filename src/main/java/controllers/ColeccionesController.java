package controllers;

import dominio.Informacion.Coleccion;
import dominio.Rol;
import io.javalin.http.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import repositorios.RepositorioColeccion;

public class ColeccionesController {

  public void crear(){

  }

  public Map<String, Object> mostrarColecciones(Context ctx){
    RepositorioColeccion rc = RepositorioColeccion.getInstance();
    Map<String, Object> model = new HashMap<>();


    Rol userRol = ctx.sessionAttribute("user_rol");

    model.put("esAdmin", userRol == Rol.ADMIN);
    model.put("estaLogueado", userRol != null);

    List<Coleccion> colecciones = rc.buscarTodas();

    model.put("colecciones", colecciones);


    return model;

  }

}
