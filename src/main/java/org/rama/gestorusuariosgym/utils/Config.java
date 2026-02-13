package org.rama.gestorusuariosgym.utils;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class Config {

    public static void escribirArchivo(String nombre,String texto){
        File archivo = new File(nombre);
        try {
            FileWriter escrito = new FileWriter(archivo,true);
            escrito.append(texto);
            escrito.append(System.lineSeparator());
            escrito.close();
        } catch (IOException e) {
            System.out.println("Error al escribir: "+e.getMessage());
        }

    }


    public static void escribirConfig(List<String> lista){
        File archivo = new File("config");
        try {
            FileWriter escrito = new FileWriter(archivo);
            StringBuilder stringBuilder = new StringBuilder();
            lista.forEach(ele -> stringBuilder.append(ele).append("\n"));
            stringBuilder.deleteCharAt(stringBuilder.lastIndexOf("\n"));
            escrito.write(stringBuilder.toString());
            escrito.close();
        } catch (IOException e) {
            System.out.println("Error al escribir: "+e.getMessage());
        }
    }
    public static void escribirCuotas(List<Integer> lista){
        File archivo = new File("cuotas");
        try {
            FileWriter escrito = new FileWriter(archivo);
            StringBuilder stringBuilder = new StringBuilder();
            lista.forEach(ele -> stringBuilder.append(ele).append("\n"));
            stringBuilder.deleteCharAt(stringBuilder.lastIndexOf("\n"));
            escrito.write(stringBuilder.toString());
            escrito.close();
        } catch (IOException e) {
            System.out.println("Error al escribir: "+e.getMessage());
        }
    }


    public static List<String> getConfig(){
        File archivo = new File("config");

        List<String> lectura = new ArrayList<>();

        try {
            Scanner reader = new Scanner(archivo);
            while(reader.hasNextLine()){
                String linea = reader.nextLine();
                lectura.add(linea);
            }

            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error al leer: "+e.getMessage());
        }
        return  lectura;
    }

    public static  List<Integer> getCuotas(){
        File archivo = new File("cuotas");

        List<Integer> lectura = new ArrayList<>();

        try {
            Scanner reader = new Scanner(archivo);
            while(reader.hasNextLine()){
                Integer linea = reader.nextInt();
                lectura.add(linea);
            }

            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error al leer: "+e.getMessage());
        }
        return  lectura;
    }


}
