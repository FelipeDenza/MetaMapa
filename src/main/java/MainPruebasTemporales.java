import dominio.Informacion.Hecho;
import fuenteDinamica.FuenteDinamica;
import fuenteProxy.demo.Conexion;
import fuenteProxy.demo.FuenteDemo;
import fuenteProxy.demo.adapter.AdaptadorFuenteDemo;
import fuenteProxy.demo.adapter.AdaptadorSistemaExternoEjemplo;
import fuenteProxy.demo.adapter.ConexionGenerica;
import fuenteProxy.demo.adapter.IProveedorDeHechos;
import fuenteProxy.demo.adapter.ProveedorApiJson;
import java.util.List;
import repositorios.RepositorioFuente;

public class MainPruebasTemporales {
  public static void main(String[] args) {

    // 2. Creas la Conexión Genérica (la parte reutilizable)
//    Conexion conexionApi1 = new ConexionGenerica();
//
//    // 3. Creas el Adaptador (el que arregla los tipos)
//    AdaptadorFuenteDemo adaptadorApi1 = new AdaptadorSistemaExternoEjemplo();
//
//    // 4. Creas la FuenteDemo
//    FuenteDemo demo1 = new FuenteDemo("Fuente Beeceptor", "https://ddssss.free.beeceptor.com/api/hechos", conexionApi1, adaptadorApi1);
//
//    System.out.println("--- Actualizando Fuente 1 ---");
//    demo1.actualizarHechos();
//    System.out.println("Hechos en caché (Fuente 1): " + demo1.leerHechos().size());

    FuenteDinamica fd = new FuenteDinamica("fuenteDinamica");

    RepositorioFuente repo = RepositorioFuente.getInstance();

    repo.guardar(fd);

  }


}
