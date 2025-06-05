package agregador;


import fuenteEstatica.dominio.adaptador.AdaptadorDesastresNaturales;
import fuenteEstatica.dominio.adaptador.AdaptadorMuertesViales;
import fuenteEstatica.dominio.adaptador.AdaptarStandard;
import fuenteEstatica.dominio.Fuente;
import fuenteEstatica.dominio.FuenteEstatica;
import globalDtos.HechoDto;
import java.util.List;

public class Main {
  public static void main(String[] args) {

   // TODO: Tests de las fuentes
    Fuente fuenteEstaticaStandar = new FuenteEstatica(
        "src/test/resources/hechos.csv", new AdaptarStandard()
    );

    List<HechoDto> hechosStandar = fuenteEstaticaStandar.leerHechos();

    hechosStandar.forEach(System.out::println);


    FuenteEstatica fuenteEstaticaFuego = new FuenteEstatica(
        "src/test/resources/fires-all.csv",new AdaptadorDesastresNaturales() );

    List<HechoDto> hechos1 = fuenteEstaticaFuego.leerHechos();
    hechos1.forEach(System.out::println);

    FuenteEstatica fuenteEstaticaMuertes = new FuenteEstatica(
        "src/test/resources/muertes_viales.csv",new AdaptadorMuertesViales());

    List<HechoDto> hechos = fuenteEstaticaMuertes.leerHechos();
    hechos.forEach(System.out::println);
  }
}
