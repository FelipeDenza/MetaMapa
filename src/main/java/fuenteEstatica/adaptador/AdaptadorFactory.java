package fuenteEstatica.adaptador;

public class AdaptadorFactory {
  public static AdaptadorCsv crear(TipoFuenteEstatica tipo) {
    return switch (tipo) {
      case DESASTRES_NATURALES -> new AdaptadorDesastresNaturales();
      case MUERTES_VIALES -> new AdaptadorMuertesViales();
      case VICTIMAS_ESTADO -> new AdaptadorVictimasEstado();
      case STANDARD -> new AdaptarStandard();
    };
  }
}
