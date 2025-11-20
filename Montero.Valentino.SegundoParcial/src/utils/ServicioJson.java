/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author Moony
 */
public class ServicioJson <T>{
    
    private Class<T[]> clase;

    public ServicioJson(Class<T[]> clase) {
        this.clase = clase;
    }
    
    public void serializarJSON(String archivo, List<T> lista){
        try(Writer writer = new FileWriter(archivo)){
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(lista, writer);    
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    
}
