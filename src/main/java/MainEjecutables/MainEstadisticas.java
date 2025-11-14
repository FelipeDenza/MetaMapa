package MainEjecutables;

import Estadisticas.CalculadorEstadistico;
import Estadisticas.EstadisticaCategoria;
import Estadisticas.EstadisticaHoraPorCategoria;
import Estadisticas.EstadisticaProvinciaPorCategoria;
import Estadisticas.EstadisticaProvinciaPorColeccion;
import repositorios.RepositorioEstadisticas;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import dominio.Solicitud.SolicitudEliminacion;
import java.util.List;
import repositorios.RepositorioColeccion;
import repositorios.RepositorioFuente;
import repositorios.RepositorioSolicitudes;

public class MainEstadisticas   {

  public static void main(String[] args) {
    System.out.println("Iniciando conexión y transacción...");
    RepositorioFuente repoFuente = RepositorioFuente.getInstance();
    RepositorioEstadisticas repoEstadistica = RepositorioEstadisticas.getInstance();
    RepositorioSolicitudes repoSolicitudes = RepositorioSolicitudes.getInstance();
    RepositorioColeccion rp = RepositorioColeccion.getInstance();
    List<Coleccion> colecciones = rp.buscarTodas();

    List<SolicitudEliminacion> bloqueadosS = repoSolicitudes.getTitulosBloqueados();

    List<String> bloqueados = bloqueadosS.stream().map(SolicitudEliminacion::getTituloHecho).toList();

    List<Fuente> todasLasFuentes = repoFuente.getFuentesNoAgregadoras();

    List<Hecho> todosLosHechos = todasLasFuentes.stream()
        .flatMap(fuente -> fuente.leerHechos().stream()).toList();


    CalculadorEstadistico calculador = new CalculadorEstadistico();

    EstadisticaCategoria nuevaEstadisticaCategoria =
          calculador.actualizarEstadisticaDeCategoria(todosLosHechos);
    repoEstadistica.guardar(nuevaEstadisticaCategoria);

     List<EstadisticaProvinciaPorCategoria> nuevaEstadisticaProvinciaCategoria =
        calculador.actualizarEstadisticaProvinciaPorCategoria(todosLosHechos);

    for (EstadisticaProvinciaPorCategoria h : nuevaEstadisticaProvinciaCategoria){

      repoEstadistica.guardar(h);
   }

    List<EstadisticaHoraPorCategoria> horaPorCategoria
          =  calculador.actualizarEstadisticaHoraPorCategoria(todosLosHechos);
    for (EstadisticaHoraPorCategoria h : horaPorCategoria){

      repoEstadistica.guardar(h);
    }

    List<EstadisticaProvinciaPorColeccion> estColeccion
        =  calculador.actualizarEstadisticaProvinciaPorColeccion(colecciones, bloqueados);

    for (EstadisticaProvinciaPorColeccion h : estColeccion){

      repoEstadistica.guardar(h);
    }

    System.out.println("¡Estadísticas guardadas! (Commit realizado)");
  }
}

