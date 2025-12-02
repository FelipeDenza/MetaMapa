package consenso;
import consenso.consensos.TipoConsenso;
import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "registrohechoconsenso")
public class RegistroHechoConsenso extends Hecho {

  // --- CAMBIO CLAVE AQUÍ ---
  // En lugar de @ManyToMany, usamos @ElementCollection para guardar Enums
  @ElementCollection(targetClass = TipoConsenso.class, fetch = FetchType.EAGER)
  @CollectionTable(
      name = "registro_hecho_consenso_algoritmos", // Nombre de tu tabla intermedia
      joinColumns = @JoinColumn(name = "registrohechoconsenso_id") // FK hacia esta clase
  )
  @Enumerated(EnumType.STRING) // Guardamos el nombre "ABSOLUTA", "MAYORIA", etc.
  @Column(name = "tipo_algoritmo") // Nombre de la columna en la tabla intermedia
  private Set<TipoConsenso> algoritmos = new HashSet<>();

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


  public Set<TipoConsenso> getAlgoritmos() {
    return algoritmos;
  }

  public void setAlgoritmos(Set<TipoConsenso> algoritmos) {
    this.algoritmos = algoritmos;
  }

  // Método utilitario para agregar uno
  public void agregarAlgoritmoCumplido(TipoConsenso algoritmo) {
    this.algoritmos.add(algoritmo);
  }
}