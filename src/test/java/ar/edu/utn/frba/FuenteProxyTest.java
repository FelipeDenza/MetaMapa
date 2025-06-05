package ar.edu.utn.frba;

import fuenteProxy.dominio.demo.Conexion;
import fuenteProxy.dominio.demo.FuenteDemo;
import fuenteProxy.dominio.demo.adapter.AdaptadorSistemaExternoEjemplo;
import globalDtos.HechoDto;
import globalDtos.UbicacionDto;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class FuenteProxyTest {

  private Conexion conexion;

  @BeforeEach
  void initConexion() {
    conexion = mock(Conexion.class);
  }

  // === REQUERIMIENTO 2 - SEGUNDA ENTREGA ===

  @SuppressWarnings("unchecked")
  @Test
  void seObtieneUnUnicoHechoPorFuenteDemo() {
    Map<String, Object> hechoFragmentado = incendioEsquel();

    AdaptadorSistemaExternoEjemplo adaptador = new AdaptadorSistemaExternoEjemplo();

    when(conexion.siguienteHecho(eq("https://incendios.com.ar/intencionales"), any()))
        .thenReturn(hechoFragmentado, (Map<String, Object>) null);

    FuenteDemo fuenteDemo = new FuenteDemo("https://incendios.com.ar/intencionales", conexion, adaptador);
    List<HechoDto> hechos = fuenteDemo.leerHechos();

    Assertions.assertEquals(1, hechos.size());
  }

  @SuppressWarnings("unchecked")
 @Test
  void seObtieneElHechoIdenticoDeEjemploPorFuenteDemo() {
    Map<String, Object> hechoFragmentado = incendioEsquel();
    AdaptadorSistemaExternoEjemplo adaptador = new AdaptadorSistemaExternoEjemplo();

    when(conexion.siguienteHecho(eq("https://incendios.com.ar/intencionales"), any()))
        .thenReturn(hechoFragmentado, (Map<String, Object>) null);

    FuenteDemo fuenteDemo = new FuenteDemo("https://incendios.com.ar/intencionales", conexion, adaptador);
    List<HechoDto> hechos = fuenteDemo.leerHechos();

    HechoDto hechoDto = hechos.get(0);

    Assertions.assertEquals("Incendio Esquel", hechoDto.getTitulo());
    Assertions.assertEquals("Criminal incendio un bosque en Esquel", hechoDto.getDescripcion());
    Assertions.assertEquals("Incendio intencional", hechoDto.getCategoria());

    UbicacionDto ubicacionHecho = hechoDto.getUbicacion();

    Assertions.assertEquals(1111, ubicacionHecho.getLatitud());
    Assertions.assertEquals(2222, ubicacionHecho.getLongitud());
  }

  @SuppressWarnings("unchecked")
 @Test
  void seObtienenDosHechoPorFuenteDemoYLosTitulosCoinciden() {
    Map<String, Object> hechoFragmentado = incendioEsquel();
    Map<String, Object> hechoFragmentado2 = incendioCatamarca();
    AdaptadorSistemaExternoEjemplo adaptador = new AdaptadorSistemaExternoEjemplo();

    when(conexion.siguienteHecho(eq("https://incendios.com.ar/intencionales"), any()))
        .thenReturn(hechoFragmentado, hechoFragmentado2, null);

    FuenteDemo fuenteDemo = new FuenteDemo("https://incendios.com.ar/intencionales", conexion,adaptador);
    List<HechoDto> hechos = fuenteDemo.leerHechos();

    Assertions.assertEquals(2, hechos.size());

    Assertions.assertEquals("Incendio Esquel", hechos.get(0).getTitulo());
    Assertions.assertEquals("Incendio Catamarca", hechos.get(1).getTitulo());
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

}
