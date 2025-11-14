package consenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "registrohechoconsenso")
public class RegistroHechoConsenso extends Hecho { // 1. Hereda de la plantilla Hecho


  @ManyToMany
  @JoinTable(
      name = "registrohechoconsenso_filtroconsenso", // Tabla de unión
      joinColumns = @JoinColumn(name = "registrohechoconsenso_id"),
      inverseJoinColumns = @JoinColumn(name = "filtroconsenso_id")
  )
  private List<FiltroConsenso> algoritmos = new ArrayList<>();

  @Transient
  private final List<Fuente> mismosAtributos = new ArrayList<>();

  public RegistroHechoConsenso() {
    super();
  }


  public RegistroHechoConsenso(Hecho hechoVirtual, Fuente primeraFuente) {
    super();

    this.setTitulo(hechoVirtual.getTitulo());
    this.setDescripcion(hechoVirtual.getDescripcion());
    this.setUbicacion(hechoVirtual.getUbicacion());
    this.setCategoria(hechoVirtual.getCategoria());
    this.setFecha(hechoVirtual.getFechaDelSuceso());

    mismosAtributos.add(primeraFuente);
  }



  public boolean tieneLosMismosAtributos(Hecho hechoAComparar) {

    final double EPSILON = 0.00001;

    if (hechoAComparar == null || hechoAComparar.getUbicacion() == null || this.getUbicacion() == null) {
      return false;
    }

    double latitudCurada = this.getUbicacion().getLatitud();
    double latitudVirtual = hechoAComparar.getUbicacion().getLatitud();

    double longitudCurada = this.getUbicacion().getLongitud();
    double longitudVirtual = hechoAComparar.getUbicacion().getLongitud();

    boolean mismaLat = Math.abs(latitudCurada - latitudVirtual) < EPSILON;
    boolean mismaLon = Math.abs(longitudCurada - longitudVirtual) < EPSILON;

    boolean mismaUbicacion = mismaLat && mismaLon;


    boolean mismoTitulo = false;
    if (this.getTitulo() != null && hechoAComparar.getTitulo() != null) {
      mismoTitulo = this.getTitulo().trim().equalsIgnoreCase(hechoAComparar.getTitulo().trim());
    }



    return mismoTitulo && mismaUbicacion;
  }

  public void agregarFuente(Fuente fuente) {
    if(!mismosAtributos.contains(fuente)) {
      mismosAtributos.add(fuente);
    }
  }

  public int cantidadHechosIguales() {
    return mismosAtributos.size();
  }

  public List<Fuente> getFuentes() {
    return mismosAtributos;
  }

  public boolean tieneFuenteDistintaA(List<Fuente> fuentesAComparar) {
    return mismosAtributos.stream().anyMatch(f -> !fuentesAComparar.contains(f));
  }

  public List<FiltroConsenso> getAlgoritmos() { return algoritmos; }

  public void setAlgoritmos(List<FiltroConsenso> algoritmos) { this.algoritmos = algoritmos; }
}