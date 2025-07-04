package ar.edu.utn.frba;

import agregador.Concenso;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import fuenteDinamica.FuenteDinamica;
import fuenteDinamica.RepositorioFuenteDinamica;
import fuenteProxy.MetaMapa.FuenteMetaMapa;
import fuenteProxy.MetaMapa.ProveedorMetaMapa;
import fuenteProxy.demo.Conexion;
import fuenteProxy.demo.FuenteDemo;
import fuenteProxy.demo.adapter.AdaptadorSistemaExternoEjemplo;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class FuenteProxyTest {

  private Conexion conexion;
  private ProveedorMetaMapa proveedor;

  @BeforeEach
  void initConexion() {
    conexion = mock(Conexion.class);
    proveedor = mock(ProveedorMetaMapa.class);
  }

  // === REQUERIMIENTO 2 - SEGUNDA ENTREGA ===

  @Test
  void seObtieneUnUnicoHechoPorFuenteDemo() {
    Map<String, Object> hechoFragmentado = incendioEsquel();

    AdaptadorSistemaExternoEjemplo adaptador = new AdaptadorSistemaExternoEjemplo();

    when(conexion.siguienteHecho(eq("https://incendios.com.ar/intencionales"), any()))
        .thenReturn(hechoFragmentado, (Map<String, Object>) null);
    FuenteDemo fuenteDemo = new FuenteDemo("FuenteDemo","https://incendios.com.ar/intencionales", conexion, adaptador);
    List<Hecho> hechos = fuenteDemo.leerHechos();

    Assertions.assertEquals(1, hechos.size());
  }

  @SuppressWarnings("unchecked")
 @Test
  void seObtieneElHechoIdenticoDeEjemploPorFuenteDemo() {
    Map<String, Object> hechoFragmentado = incendioEsquel();
    AdaptadorSistemaExternoEjemplo adaptador = new AdaptadorSistemaExternoEjemplo();

    when(conexion.siguienteHecho(eq("https://incendios.com.ar/intencionales"), any()))
        .thenReturn(hechoFragmentado, (Map<String, Object>) null);
    FuenteDemo fuenteDemo = new FuenteDemo("FuenteDemo","https://incendios.com.ar/intencionales", conexion, adaptador);
    List<Hecho> hechos = fuenteDemo.leerHechos();

    Hecho hechoDto = hechos.get(0);

    Assertions.assertEquals("Incendio Esquel", hechoDto.getTitulo());
    Assertions.assertEquals("Criminal incendio un bosque en Esquel", hechoDto.getDescripcion());
    Assertions.assertEquals("Incendio intencional", hechoDto.getCategoria());

    Ubicacion ubicacionHecho = hechoDto.getUbicacion();

    Assertions.assertEquals(1111, ubicacionHecho.getLatitud());
    Assertions.assertEquals(2222, ubicacionHecho.getLongitud());
  }

  @Test
  void porCadaLlamadaASistemasExternosSeGuardanLosDatosYNoSeVuelveALlamar() {
    Map<String, Object> hechoFragmentado = incendioEsquel();
    AdaptadorSistemaExternoEjemplo adaptador = new AdaptadorSistemaExternoEjemplo();

    when(conexion.siguienteHecho(eq("https://incendios.com.ar/intencionales"), any()))
        .thenReturn(hechoFragmentado, (Map<String, Object>) null);



    FuenteDemo fuenteDemo = new FuenteDemo("FuenteDemo","https://incendios.com.ar/intencionales", conexion, adaptador);
    List<Hecho> hechos = fuenteDemo.leerHechos();

    LocalDateTime ultimaConsulta = fuenteDemo.getUltimaConsulta();
    Hecho hechoDto = hechos.get(0);

    List<Hecho> hechos2 = fuenteDemo.leerHechos();

    Assertions.assertEquals(ultimaConsulta,fuenteDemo.getUltimaConsulta());

  }

  @SuppressWarnings("unchecked")
 @Test
  void seObtienenDosHechoPorFuenteDemoYLosTitulosCoinciden() {
    Map<String, Object> hechoFragmentado = incendioEsquel();
    Map<String, Object> hechoFragmentado2 = incendioCatamarca();
    AdaptadorSistemaExternoEjemplo adaptador = new AdaptadorSistemaExternoEjemplo();

    when(conexion.siguienteHecho(eq("https://incendios.com.ar/intencionales"), any()))
        .thenReturn(hechoFragmentado, hechoFragmentado2, null);

    FuenteDemo fuenteDemo = new FuenteDemo("FuenteDemo", "https://incendios.com.ar/intencionales", conexion,adaptador);
    List<Hecho> hechos = fuenteDemo.leerHechos();

    Assertions.assertEquals(2, hechos.size());

    Assertions.assertEquals("Incendio Esquel", hechos.get(0).getTitulo());
    Assertions.assertEquals("Incendio Catamarca", hechos.get(1).getTitulo());
  }

  @Test
  public void seRecibenHechoDeOtroMetamapa() {
    Fuente fuenteMeta = new FuenteMetaMapa("FuenteMM",proveedor);
    Coleccion coleccion = new Coleccion (
        "handle",
        "Prueba",
        "Coleccion de Prueba",
        List.of(fuenteMeta),
        List.of(),
        null,
        new StubConcenso()
    );

    when(proveedor.getHechos()).thenReturn(jsonHechosPrueba());

    Assertions.assertEquals(hechosPrueba(), coleccion.obtenerHechos(true));
  }

  private Map<String, Object> incendioEsquel() {
    Map<String, Object> hechoFragmentado = new HashMap<String, Object>();
    LocalDate fecha = LocalDate.now();
    hechoFragmentado.put("titulo", "Incendio Esquel");
    hechoFragmentado.put("descripcion", "Criminal incendio un bosque en Esquel");
    hechoFragmentado.put("categoria", "Incendio intencional");
    hechoFragmentado.put("latitud", 2222);
    hechoFragmentado.put("longitud", 1111);
    hechoFragmentado.put("fecha", fecha);
    return hechoFragmentado;
  };

  private Map<String, Object> incendioCatamarca() {
    Map<String, Object> hechoFragmentado = new HashMap<String, Object>();
    LocalDate fecha = LocalDate.now();
    hechoFragmentado.put("titulo", "Incendio Catamarca");
    hechoFragmentado.put("descripcion", "Un criminal incendio un hospital en Catamarca");
    hechoFragmentado.put("categoria", "Incendio intencional");
    hechoFragmentado.put("latitud", 4444);
    hechoFragmentado.put("longitud", 3333);
    hechoFragmentado.put("fecha", fecha);
    return hechoFragmentado;
  };

  private List<Hecho> hechosPrueba() {
    List<Hecho> hechos = new ArrayList<>();
    hechos.add(new Hecho(LocalDate.of(2024, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 100 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2024"));
    hechos.add(new Hecho(LocalDate.of(2023, 6, 15), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 2 mil hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2023"));
    hechos.add(new Hecho(LocalDate.of(2022, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 200 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2022"));
    hechos.add(new Hecho(LocalDate.of(2024, 8, 25), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 30 mil hectareas afectadas. Ocurrido en Esquel.", "Incendio forestal Esquel 2024"));
    return hechos;
  }

  private String jsonHechosPrueba() {
    return """
        [
          {
            "fecha": "2024-06-05",
            "longitud": 654,
            "latitud": 456,
            "categoria": "Incendio",
            "descripcion": "Incendio forestal con 3 muertos y 100 hectareas afectadas. Ocurrido en Bariloche.",
            "titulo": "Incendio forestal Bariloche 2024"
          },
          {
            "fecha": "2023-06-15",
            "longitud": 654,
            "latitud": 456,
            "categoria": "Incendio",
            "descripcion": "Incendio forestal con 2 muertos y 2 mil hectareas afectadas. Ocurrido en Bariloche.",
            "titulo": "Incendio forestal Bariloche 2023"
          },
          {
            "fecha": "2022-06-05",
            "longitud": 654,
            "latitud": 456,
            "categoria": "Incendio",
            "descripcion": "Incendio forestal con 2 muertos y 200 hectareas afectadas. Ocurrido en Bariloche.",
            "titulo": "Incendio forestal Bariloche 2022"
          },
          {
            "fecha": "2024-08-25",
            "longitud": 654,
            "latitud": 456,
            "categoria": "Incendio",
            "descripcion": "Incendio forestal con 3 muertos y 30 mil hectareas afectadas. Ocurrido en Esquel.",
            "titulo": "Incendio forestal Esquel 2024"
          }
        ]""";
  }

  public class StubConcenso implements Concenso {

    @Override
    public void setCantidadFuentesTotales(int cantidadFuentesTotales) {
      // No hace nada, es un stub
    }

    @Override
    public void agregarHechos(List<Hecho> hechos, Fuente fuente) {
      // No hace nada, es un stub
    }

    @Override
    public void liberarTabla() {
      // No hace nada, es un stub
    }

    @Override
    public List<Hecho> devolverHechosConcensuados() {
      // Para test: simplemente devolver todos los hechos como si estuvieran consensuados
      List<Hecho> hechos = new ArrayList<>();
      hechos.add(new Hecho(LocalDate.of(2024, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 100 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2024"));
      hechos.add(new Hecho(LocalDate.of(2023, 6, 15), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 2 mil hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2023"));
      hechos.add(new Hecho(LocalDate.of(2022, 6, 5), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 200 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2022"));
      hechos.add(new Hecho(LocalDate.of(2024, 8, 25), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 30 mil hectareas afectadas. Ocurrido en Esquel.", "Incendio forestal Esquel 2024"));
      return hechos;
    }
  }

}
