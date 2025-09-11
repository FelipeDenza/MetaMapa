package concenso;

import java.util.List;

public interface AlgoritmoConcenso {
  boolean esConcensuado(RegistroHechoConcenso registro, List<RegistroHechoConcenso> listaRegistros, int fuentesTotales);
}
