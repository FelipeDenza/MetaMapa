package ar.edu.utn.frba.dds.Informacion;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

import ar.edu.utn.frba.dds.criterio.CriterioPertenencia;


public class FuenteEstatica implements Fuente {
    private String rutaArchivo;

    public FuenteEstatica(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public List<Hecho> obtenerHechos(CriterioPertenencia criterio, List<String> titulosBloqueados) {
        List<Hecho> hechos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            br.readLine(); // encabezado
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",", -1);

                String titulo = datos[0];
                if (titulosBloqueados.contains(titulo)) continue;

                String descripcion = datos[1];
                String categoria = datos[2];
                double latitud = Double.parseDouble(datos[3]);
                double longitud = Double.parseDouble(datos[4]);
                LocalDate fechaHecho = LocalDate.parse(datos[5]);

                Hecho hecho = new Hecho(titulo, descripcion, categoria, latitud, longitud, fechaHecho, "csv");

                if (criterio.aplicaA(hecho)) {
                    hechos.add(hecho);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return hechos;
    }
}
