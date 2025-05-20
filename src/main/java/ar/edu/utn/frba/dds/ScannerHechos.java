package ar.edu.utn.frba.dds;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import ar.edu.utn.frba.dds.Informacion.Hecho;
import au.com.bytecode.opencsv.CSVReader;

public class ScannerHechos {

  // public List<Hecho> readCSV(String pathCsv) {
  //   List<Hecho> hechos = new ArrayList<>();

  //   try {
  //     CSVReader csvReader = new CSVReader(abrirArchivo(pathCsv));
  //     String[] values;
  //     csvReader.readNext(); // Saltar la línea de encabezados

  //     while ((values = csvReader.readNext()) != null) {
  //       if (values.length == 0 || values[0].isBlank()) {
  //         continue;
  //       }
  //       values = Arrays.stream(values).map(String::trim).toArray(String[]::new);
  //       String titulo = values[0];
  //       Hecho repetido = devolverElRepetido(titulo,hechos);
  //       if (repetido != null) {  //si no esta vacio
  //         hechos.remove(repetido);
  //       }
  //       String descripcion = values[1];
  //       String categoria = values[2];
  //       int latitud = Integer.parseInt(values[3]);
  //       int longitud = Integer.parseInt(values[4]);
  //       Ubicacion ubicacion = new Ubicacion(latitud,longitud);
  //       String fechaDelHechoString = values[5]; // asegurate del formato

  //       DateTimeFormatter formatoDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  //       LocalDate fechaDelHecho = LocalDate.parse(fechaDelHechoString, formatoDate);

  //       Hecho hecho = new Hecho(fechaDelHecho,ubicacion, categoria, descripcion,titulo );
  //       hechos.add(hecho);
  //     }
  //   }catch (IOException  ioException){ //ioException agarra cualquier error de entrada/salida
  //     throw new RuntimeException("Error al leer el archivo desde ruta relativa" + ioException.getMessage());
  //   }
  //   return hechos;

  // }

  // private FileReader abrirArchivo(String pathCsv){
  //   try {
  //     FileReader file = new FileReader(pathCsv);
  //     return file;
  //   }catch (FileNotFoundException fileNotFoundException){
  //     throw new RuntimeException("Error al abrir el archivo "+ fileNotFoundException.getMessage());
  //   }
  // }

  // private Hecho devolverElRepetido(String titulo, List<Hecho> hechos) {
  //   return hechos.stream()
  //       .filter(hecho -> hecho.getTitulo().equals(titulo))
  //       .findFirst()
  //       .orElse(null);
  // }

}

