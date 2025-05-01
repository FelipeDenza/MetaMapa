package ar.edu.utn.frba.dds;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import au.com.bytecode.opencsv.CSVReader;
import java.util.AbstractMap.SimpleEntry;

public class CSVscanner {

  public List<Hecho> readCSV(String pathCsv) {
    List<Hecho> hechos = new ArrayList<>();
    try {
      CSVReader csvReader = new CSVReader(abrirArchivo(pathCsv));
      String[] values;
      csvReader.readNext(); // Saltar la línea de encabezados
      while ((values = csvReader.readNext()) != null) {
        String titulo = values[0];
        Hecho repetido = devolverElRepetido(titulo,hechos);
        if (repetido != null) {//si no esta vacio
          hechos.remove(repetido);
        }
        String descripcion = values[1];
        String categoria = values[2];
        int latitud = Integer.parseInt(values[3]);
        int longitud = Integer.parseInt(values[4]);
        SimpleEntry<Integer,Integer> ubicacion = new SimpleEntry<Integer,Integer>(latitud,longitud);
        String fechaDelHecho = values[5]; // asegurate del formato

        Hecho hecho = new Hecho(fechaDelHecho,ubicacion, categoria, descripcion,titulo );
        hechos.add(hecho);
      }
    }catch (IOException  ioException){
      throw new Exception(ioException.getMessage());
    }
    return hechos;

  }


  private FileReader abrirArchivo(String pathCsv){
    try {
      FileReader file = new FileReader(pathCsv);
      return file;
    }catch (FileNotFoundException  fileNotFoundException){
      throw new Exception("Error al abrir el archivo "+fileNotFoundException.getMessage());
    }
  }
  private Hecho devolverElRepetido(String titulo, List<Hecho> hechos){
    Hecho repetido = null;
    if(!hechos.isEmpty()){
      repetido = hechos.stream().filter(hecho -> hecho.getTitulo().equals(titulo))
          .toList().get(0);
    }
    return repetido;
  }
}
