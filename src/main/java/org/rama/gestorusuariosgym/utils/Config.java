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


    public static void escribirConfig(String[] lista){
        File archivo = new File("config");
        try {
            FileWriter escrito = new FileWriter(archivo);
            StringBuilder stringBuilder = new StringBuilder();
            for(String ele : lista)
                stringBuilder.append(ele).append("\n");

            stringBuilder.deleteCharAt(stringBuilder.lastIndexOf("\n"));
            escrito.write(stringBuilder.toString());
            escrito.close();
        } catch (IOException e) {
            System.out.println("Error al escribir: "+e.getMessage());
        }
    }
    public static void escribirCuotas(int[] lista){
        File archivo = new File("cuotas");
        try {
            FileWriter escrito = new FileWriter(archivo);
            StringBuilder stringBuilder = new StringBuilder();
            for(int ele : lista)
                 stringBuilder.append(ele).append("\n");

            stringBuilder.deleteCharAt(stringBuilder.lastIndexOf("\n"));
            escrito.write(stringBuilder.toString());
            escrito.close();
        } catch (IOException e) {
            System.out.println("Error al escribir: "+e.getMessage());
        }
    }


    public static String[] getConfig(){
        File archivo = new File("config");

        String[] lectura = new String[3];

        try {
            Scanner reader = new Scanner(archivo);
            int i = 0;
            while(reader.hasNextLine()){
                String linea = reader.nextLine();
                lectura[i] = linea;
                i++;
            }

            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error al leer: "+e.getMessage());
        }
        return  lectura;
    }

    public static  int[] getCuotas(){
        File archivo = new File("cuotas");

        int[] lectura = new int[2];

        try {
            Scanner reader = new Scanner(archivo);
            int i =0;
            while(reader.hasNextLine()){
                int linea = reader.nextInt();
                lectura[i] = linea;
                i++;
            }

            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error al leer: "+e.getMessage());
        }
        return  lectura;
    }

}
