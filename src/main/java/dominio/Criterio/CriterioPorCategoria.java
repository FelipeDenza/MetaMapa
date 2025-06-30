package dominio.Criterio;


import dominio.Informacion.Hecho;

public class CriterioPorCategoria implements Criterio {
    private String categoria;

    public CriterioPorCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean aplica(Hecho hecho) {
        return hecho.getCategoria().equalsIgnoreCase(categoria);
    }
}
