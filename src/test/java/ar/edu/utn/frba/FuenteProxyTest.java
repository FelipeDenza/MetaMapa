package ar.edu.utn.frba;

import consenso.FiltroConsenso;
import consenso.RegistroHechoConsenso;
import dominio.Informacion.Coleccion;
import dominio.Informacion.Fuente;
import fuenteProxy.CacheProxy;
import fuenteProxy.MetaMapa.FuenteMetaMapa;
import fuenteProxy.demo.Conexion;
import fuenteProxy.demo.FuenteDemo;
import fuenteProxy.demo.adapter.AdaptadorSistemaExternoEjemplo;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion.Ubicacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repositorios.RepositorioConsensuados;
import testDB.MainTest;

import static org.mockito.Mockito.*;

public class FuenteProxyTest {

  private Conexion conexion;
  @BeforeEach
  void setup() throws Exception {
    MainTest.clearDatabase();
    MainTest.setupDatabase();
    conexion = mock(Conexion.class);
  }

  // === REQUERIMIENTO 2 - SEGUNDA ENTREGA ===


  @Test
  void seObtieneUnUnicoHechoPorFuenteDemo() {
    Map<String, Object> hechoFragmentado = incendioEsquel();

    AdaptadorSistemaExternoEjemplo adaptador = new AdaptadorSistemaExternoEjemplo();

    CacheProxy.getInstance().retornarCacheDemo().clear();

    when(conexion.siguienteHecho(eq("https://incendios.com.ar/intencionales"), any()))
        .thenReturn(hechoFragmentado, (Map<String, Object>) null);
    FuenteDemo fuenteDemo = new FuenteDemo("FuenteDemo","https://incendios.com.ar/intencionales", conexion, adaptador);
    fuenteDemo.actualizarHechos();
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
    CacheProxy.getInstance().retornarCacheDemo().clear();
    when(conexion.siguienteHecho(eq("https://incendios.com.ar/intencionales"), any()))
        .thenReturn(hechoFragmentado, (Map<String, Object>) null);



    FuenteDemo fuenteDemo = new FuenteDemo("FuenteDemo","https://incendios.com.ar/intencionales", conexion, adaptador);

    fuenteDemo.actualizarHechos();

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
    fuenteDemo.actualizarHechos();
    List<Hecho> hechos = fuenteDemo.leerHechos();

    Assertions.assertEquals(2, hechos.size());

    Assertions.assertEquals("Incendio Esquel", hechos.get(0).getTitulo());
    Assertions.assertEquals("Incendio Catamarca", hechos.get(1).getTitulo());
  }


  private Map<String, Object> incendioEsquel() {
    Map<String, Object> hechoFragmentado = new HashMap<String, Object>();
    LocalDateTime fecha = LocalDateTime.now();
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
    LocalDateTime fecha = LocalDateTime.now();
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
    hechos.add(new Hecho(LocalDateTime.of(2024, 6, 5,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 100 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2024"));
    hechos.add(new Hecho(LocalDateTime.of(2023, 6, 15,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 2 mil hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2023"));
    hechos.add(new Hecho(LocalDateTime.of(2022, 6, 5,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 2 muertos y 200 hectareas afectadas. Ocurrido en Bariloche.", "Incendio forestal Bariloche 2022"));
    hechos.add(new Hecho(LocalDateTime.of(2024, 8, 25,0,0), new Ubicacion(654, 456), "Incendio", "Incendio forestal con 3 muertos y 30 mil hectareas afectadas. Ocurrido en Esquel.", "Incendio forestal Esquel 2024"));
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


  public class StubConcenso extends FiltroConsenso {

    public StubConcenso() {}
    public  boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaRegistros, int fuentesTotales){
      return true;
    }

    public void liberarTabla() {
      // No hace nada, es un stub
    }

    @Override
    public String getNombre() {
      return "stubConcenso";
    }


    @Override
    public  List<Hecho> devolverHechosConsensuados(Fuente fuente, RepositorioConsensuados repo){
      // Para test: simplemente devolver todos los hechos como si estuvieran consensuados
      return List.of(
          new Hecho(LocalDateTime.of(2025, 1, 15,0,0), new Ubicacion(-10, -10), "Incendio", "Incendio en bosque", "Fuego 1"),
          new Hecho(LocalDateTime.of(2025, 5, 5,0,0), new Ubicacion(-20, -20), "Incendio", "Otro incendio", "Fuego 2"),
          new Hecho(LocalDateTime.of(2024, 3, 10,0,0), new Ubicacion(-30, -30), "Incendio", "Año anterior", "Fuego 3"),
          new Hecho(LocalDateTime.of(2025, 6, 1,0,0), new Ubicacion(-40, -40), "Inundación", "Otra categoría", "Agua")
      );
    }
  }
}


