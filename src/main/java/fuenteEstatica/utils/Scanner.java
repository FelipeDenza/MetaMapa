package fuenteEstatica.utils;

import dominio.Informacion.Hecho;
import fuenteEstatica.adaptador.AdaptadorCsv;
import java.util.List;

public interface Scanner {
  List<Hecho> scannear(String rutaArchivo, AdaptadorCsv adaptador);
}
