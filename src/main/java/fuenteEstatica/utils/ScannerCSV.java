package fuenteEstatica.utils;

import au.com.bytecode.opencsv.CSVReader;
import fuenteEstatica.adaptador.AdaptadorCsv;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import dominio.Informacion.Hecho;
import dominio.Informacion.Ubicacion;
import java.util.Map;


public class ScannerCSV {

  public ScannerCSV() {}

  public List<Hecho> scannear(String rutaArchivo, AdaptadorCsv adaptador) {
    List<Hecho> hechos = new ArrayList<>();

    try (CSVReader reader = new CSVReader(abrirArchivo(rutaArchivo), adaptador.separador())) {
      String[] headers = reader.readNext();
      String[] fila;
      while ((fila = reader.readNext()) != null) {
        Map<String, String> datos = new HashMap<>();
        for (int i = 0; i < headers.length && i < fila.length; i++) {
          datos.put(headers[i].trim().toLowerCase(), fila[i].trim());
        }
        Hecho hechoACargar = adaptador.adaptar(datos);
        if(hechoACargar != null) {
          hechos.add(hechoACargar);
        }
      }
    } catch (IOException e) {
      throw new RuntimeException("Error leyendo CSV", e);
    }

    return hechos;
  }





  private FileReader abrirArchivo(String pathCsv){
    try {
      FileReader file = new FileReader(pathCsv);
      return file;
    }catch (FileNotFoundException fileNotFoundException){
      throw new RuntimeException("Error al abrir el archivo "+ fileNotFoundException.getMessage());
    }
  }



//  public List<HechoDto> scannear(String rutaArchivo) {
//    List<HechoDto> hechos = new ArrayList<>();
//
//    CSVReader csvReader = new CSVReader(abrirArchivo(rutaArchivo));
//
//    try {
//      String[] values;
//      csvReader.readNext(); // Saltar la línea de encabezados
//
//      while ((values = csvReader.readNext()) != null) {
//        if (values.length == 0 || values[0].isBlank()) {
//          continue;
//        }
//        values = Arrays.stream(values).map(String::trim).toArray(String[]::new);
//        String titulo = values[0];
//        HechoDto repetido = devolverElRepetido(titulo,hechos);
//        if (repetido != null) {  //si no esta vacio
//          hechos.remove(repetido);
//        }
//        String descripcion = values[1];
//        String categoria = values[2];
//        int latitud = Integer.parseInt(values[3]);
//        int longitud = Integer.parseInt(values[4]);
//        UbicacionDto ubicacion = new UbicacionDto(latitud, longitud);
//        String fechaDelHechoString = values[5]; // asegurate del formato
//
//        DateTimeFormatter formatoDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//        LocalDate fechaDelHecho = LocalDate.parse(fechaDelHechoString, formatoDate);
//
//        HechoDto hecho = new HechoDto(fechaDelHecho,ubicacion, categoria, descripcion,titulo );
//        hechos.add(hecho);
//      }
//    }catch (IOException ioException){ //ioException agarra cualquier error de entrada/salida
//      throw new RuntimeException("Error al leer el archivo desde ruta relativa" + ioException.getMessage());
//    }
//    return hechos;
//
//  }
//
//  private FileReader abrirArchivo(String pathCsv){
//    try {
//      FileReader file = new FileReader(pathCsv);
//      return file;
//    }catch (FileNotFoundException fileNotFoundException){
//      throw new RuntimeException("Error al abrir el archivo "+ fileNotFoundException.getMessage());
//    }
//  }
//
//  private HechoDto devolverElRepetido(String titulo, List<HechoDto> hechos) {
//    return hechos.stream()
//        .filter(hecho -> hecho.getTitulo().equals(titulo))
//        .findFirst()
//        .orElse(null);
//  }

}