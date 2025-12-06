package dominio.contribuyentePreg;

import dominio.Usuario;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class ContribuyenteIdentificado extends Contribuyente {




  @OneToOne(fetch = FetchType.LAZY) // O @ManyToOne si un usuario puede tener varias "personalidades" de contribuyente
  @JoinColumn(name = "id_autor")
  private Usuario usuario;

  @Column
  private LocalDateTime fechaAlta;

  public ContribuyenteIdentificado(){}

  public ContribuyenteIdentificado(Usuario u) {
    this. usuario = u;
    this.fechaAlta = LocalDateTime.now();
  }

  @Override
  public boolean puedeEditar() {
    return true;
  }

  public String getNombre() {
    return usuario.getNombre();
  }

  public Integer getEdad() {
    return usuario.getEdad();
  }

  public Long getId() {
    return usuario.getId();
  }
    @Override
    public String toString() {
        return getNombre();
    }
}
