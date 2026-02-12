package org.rama.gestorusuariosgym.utils;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.*;
import java.util.*;

public class Config {

    public static void escribirArchivo(String nombre,String texto){
        File archivo = new File(nombre);
        try {
            FileWriter escrito = new FileWriter(archivo);
            escrito.write(texto);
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

    public static void main(String[] args) {
        List<Integer> cuotas = getCuotas();
        cuotas.forEach(System.out::println);
    }
}
