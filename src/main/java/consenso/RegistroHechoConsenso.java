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

    // 7. COPIA los atributos del hecho virtual a ESTE objeto
    this.setTitulo(hechoVirtual.getTitulo());
    this.setDescripcion(hechoVirtual.getDescripcion());
    this.setUbicacion(hechoVirtual.getUbicacion());
    this.setCategoria(hechoVirtual.getCategoria());
    this.setFecha(hechoVirtual.getFechaDelSuceso());

    // Guarda la fuente en la lista transitoria
    mismosAtributos.add(primeraFuente);
  }



  // 8. Lógica de Negocio (Ahora se compara a sí misma)
  public boolean tieneLosMismosAtributos(Hecho hechoAComparar) {
    // Compara los atributos de ESTE objeto con el otro hecho
    return this.getTitulo().equals(hechoAComparar.getTitulo())
        && this.getDescripcion().equals(hechoAComparar.getDescripcion())
        && this.getUbicacion() == hechoAComparar.getUbicacion();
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