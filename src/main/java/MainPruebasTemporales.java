
import fuenteProxy.demo.FuenteDemo;
import fuenteProxy.demo.adapter.AdaptadorSistemaExternoEjemplo;
import repositorios.RepositorioFuentes;

public class MainPruebasTemporales {
  public static void main(String[] args) {
    RepositorioFuentes repo = RepositorioFuentes.getInstance();

    // Crear una FuenteDemo de prueba
    FuenteDemo demo = new FuenteDemo(
        "Fuente demo 1",
        "http://localhost:8080/api/hechos",
        null,
        new AdaptadorSistemaExternoEjemplo()
    );

    // Persistir en la BD
    repo.AgregarDemo(demo);

    // Consultar de vuelta
    var demos = repo.getFuentesDemo();
    System.out.println("Cantidad de FuenteDemo persistidas: " + demos.size());
    demos.forEach(f -> {
      System.out.println("Id=" + f.getId() + ", nombre=" + f.getNombre() + ", ultimaConsulta=" + f.getUltimaConsulta());
    });
  }


}
