package consenso;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.List;
import repositorios.RepositorioConsensuados;

public interface FiltroConsenso {
 List<Hecho> devolverHechosConsensuados(Fuente fuente, RepositorioConsensuados repo);
}
