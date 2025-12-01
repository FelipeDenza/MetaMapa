package consenso.consensos;

import consenso.RegistroHechoConsenso;
import java.util.List;

public enum TipoConsenso {

  ABSOLUTA {

    @Override
    public String getNombre() {
      return "Consenso Absoluto";
    }

    @Override
    public boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaConflictos, int fuentesTotales) {
      // "si todas las fuentes del nodo contienen el mismo"
      return registro.cantidadHechosIguales() == fuentesTotales;
    }
  },

  MAYORIA_SIMPLE {
    @Override
    public String getNombre() {
      return "Consenso Mayoria Simple";
    }
    @Override
    public boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaConflictos, int fuentesTotales) {
      // "si al menos la mitad de las fuentes del nodo contienen el mismo hecho"
      return registro.cantidadHechosIguales() * 2 >= fuentesTotales;
    }
  },

  MULTIPLES_MENCIONES {
    @Override
    public String getNombre() {
      return "Consenso Multiples Menciones";
    }
    @Override
    public boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaConflictos, int fuentesTotales) {
      // "si al menos dos fuentes... contienen un mismo hecho"
      boolean alMenosDos = registro.cantidadHechosIguales() >= 2;

      // "y ninguna otra fuente del nodo contiene otro de igual título pero diferentes atributos"
      // listaConflictos trae todos los hechos con el mismo título.
      // Si el tamaño es 1, significa que no hay versiones contradictorias de este título.
      boolean sinConflictos = listaConflictos.size() == 1;

      return alMenosDos && sinConflictos;
    }
  },

  SIN_CONSENSO {
    @Override
    public String getNombre() {
      return "Sin Consenso";
    }
    @Override
    public boolean esConsensuado(RegistroHechoConsenso r, List<RegistroHechoConsenso> l, int t) {
      return false;
    }
  };

public abstract String getNombre();

  public abstract boolean esConsensuado(RegistroHechoConsenso registro, List<RegistroHechoConsenso> listaConflictos, int fuentesTotales);
}