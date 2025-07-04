import dominio.Informacion.Fuente;
import fuenteEstatica.adaptador.AdaptadorDesastresNaturales;
import fuenteEstatica.adaptador.AdaptadorMuertesViales;
import fuenteEstatica.adaptador.AdaptarStandard;
import fuenteEstatica.FuenteEstatica;
import dominio.Informacion.Hecho;
import java.util.List;

/*public class Main {
  public static void main(String[] args) {

   // TODO: Tests de las fuentes
    Fuente fuenteEstaticaStandar = new FuenteEstatica(
        "src/test/resources/hechos.csv", new AdaptarStandard()
    );

    List<Hecho> hechosStandar = fuenteEstaticaStandar.leerHechos();

    hechosStandar.forEach(System.out::println);


    FuenteEstatica fuenteEstaticaFuego = new FuenteEstatica(
        "src/test/resources/fires-all.csv",new AdaptadorDesastresNaturales() );

    List<Hecho> hechos1 = fuenteEstaticaFuego.leerHechos();
    hechos1.forEach(System.out::println);

    FuenteEstatica fuenteEstaticaMuertes = new FuenteEstatica(
        "src/test/resources/muertes_viales.csv",new AdaptadorMuertesViales());

    List<Hecho> hechos = fuenteEstaticaMuertes.leerHechos();
    hechos.forEach(System.out::println);
  }
}*/
