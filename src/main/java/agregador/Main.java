package agregador;


import fuenteEstatica.dominio.adaptador.AdaptadorDesastresNaturales;
import fuenteEstatica.dominio.adaptador.AdaptadorMuertesViales;
import fuenteEstatica.dominio.adaptador.AdaptadorPersonalizado;
import fuenteEstatica.dominio.adaptador.AdaptarStandar;
import fuenteEstatica.dominio.Fuente;
import fuenteEstatica.dominio.FuenteEstatica;
import globalDtos.HechoDto;
import java.util.List;

public class Main {
  public static void main(String[] args) {

   // TODO: Tests de las fuentes
//    AdaptadorPersonalizado adaptadorPersonalizadoFuego = new AdaptadorPersonalizado(
//        "fecha", "Lat", "Lng", "causa", "municipio", "municipio", ',' );
//
//    FuenteEstatica fuenteEstaticaFuego= new FuenteEstatica(
//        "src/test/resources/fires-all.csv", adaptadorPersonalizadoFuego);
//
//    List<HechoDto> hechosFuego = fuenteEstaticaFuego.leerHechos();
//    hechosFuego.forEach(System.out::println);

    AdaptadorPersonalizado adaptadorPersonalizadoDesastreNaturales = new AdaptadorPersonalizado(
        "Entry Date", "Latitude", "Longitude", "Disaster Group", "Classification Key", "Event Name", ';' );

    FuenteEstatica fuenteEstaticDesastreNaturales= new FuenteEstatica(
        "src/test/resources/desastres_naturales.csv", adaptadorPersonalizadoDesastreNaturales);

    List<HechoDto> hechoDesastreNaturales = fuenteEstaticDesastreNaturales.leerHechos();
    hechoDesastreNaturales.forEach(System.out::println);

//    FuenteEstatica fuenteEstaticaFuego = new FuenteEstatica(
//        "src/test/resources/fires-all.csv",new AdaptadorDesastresNaturales() );
//
//    List<HechoDto> hechosFuego = fuenteEstaticaFuego.leerHechos();
//    hechosFuego.forEach(System.out::println);

//    AdaptadorPersonalizado adaptadorPersonalizadoMuertesViales = new AdaptadorPersonalizado(
//        "fecha_hecho", "Latitud", "Longitud", "modo_produccion_hecho", "victima_sexo", "provincia_nombre", ';' );
//
//    FuenteEstatica fuenteEstaticaMuertes = new FuenteEstatica(
//        "src/test/resources/muertes_viales.csv", adaptadorPersonalizadoMuertesViales);
//
//    List<HechoDto> hechosMuertesViales = fuenteEstaticaMuertes.leerHechos();
//    hechosMuertesViales.forEach(System.out::println);
//
//
//
//    AdaptadorPersonalizado adaptadorPersonalizadoStandar = new AdaptadorPersonalizado(
//        "Fecha", "Latitud", "Longitud", "Categoria", "Descripcion", "TituLo", ',' );
//
//    Fuente fuenteEstaticaStandar = new FuenteEstatica(
//        "src/test/resources/hechos.csv", adaptadorPersonalizadoStandar
//    );
//
//    List<HechoDto> hechosStandar = fuenteEstaticaStandar.leerHechos();
//
//    hechosStandar.forEach(System.out::println);


  }
}
