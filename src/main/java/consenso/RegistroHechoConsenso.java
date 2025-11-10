package consenso;

import dominio.Informacion.Fuente;
import dominio.Informacion.Hecho;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*; // O jakarta.persistence.* si usas JPA 3.0+
import java.util.ArrayList;
import java.util.List;

@Entity // 1. ¡Indica que esta clase ES una tabla en la base de datos!
public class RegistroHechoConsenso {
  @Id // 2. Indica que este es el campo de ID (clave primaria)
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;


  @ManyToOne(cascade = CascadeType.ALL)
  private Hecho hecho;


  @ManyToMany
  @JoinTable(
      name = "registro_algoritmos_cumplidos", // Tabla intermedia
      joinColumns = @JoinColumn(name = "registro_id"),
      inverseJoinColumns = @JoinColumn(name = "filtro_id")
  )
  private List<FiltroConsenso> algoritmos = new ArrayList<>();


  @Transient
  private final List<Fuente> mismosAtributos = new ArrayList<>();
  RegistroHechoConsenso(Hecho hecho, Fuente primeraFuente) {
    this.hecho = hecho;
    mismosAtributos.add(primeraFuente);
  }

  public RegistroHechoConsenso() {

  }

  public boolean tieneLosMismosAtributos(Hecho hechoAComparar) {
    return hecho.equals(hechoAComparar);
  }

  public void agregarFuente(Fuente fuente) {
    if(!mismosAtributos.contains(fuente)) {
      mismosAtributos.add(fuente);
    }
  }

  public int cantidadHechosIguales() {
    return mismosAtributos.size();
  }

  public Hecho getHecho() {
    return hecho;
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
