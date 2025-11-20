/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import com.google.gson.Gson;
import exceptions.NumeroSerieInvalidoException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import utils.ServicioJson;

/**
 *
 * @author Moony
 */
public class GestorRobot implements SerializableJSON<Robot>{
    private List<Robot> listaRobot;
    private ServicioJson servicioJson;

    public GestorRobot() {
        this.listaRobot = new ArrayList<>();
        this.servicioJson = new ServicioJson<>(Robot[].class);
    }
    
    @Override
    public void guardarDatos(String archivo){
        this.servicioJson.serializarJSON(archivo, this.listaRobot);
    }

    
    @Override
    public void cargarDatos(String archivo) {
        List<Robot> robotsRecuperados = this.deserializarDatos(archivo);
        for(Robot r : robotsRecuperados){
            this.listaRobot.add(convertirRobot(r));
        }
    }
    
    public List<Robot> deserializarDatos(String archivo) {
    List<Robot> robots = new ArrayList<>();
    try (Reader reader = new FileReader(archivo)) {
        Gson gson = new Gson();
        List<Map<String, Object>> lista = gson.fromJson(reader, List.class);

        for (Map<String, Object> mapa : lista) {
            String tipo = (String) mapa.get("tipo");
            String nombre = (String) mapa.get("nombre");
            int energia = ((Double) mapa.get("energia")).intValue();
            int numeroSerie = ((Double) mapa.get("numeroSerie")).intValue();

            if ("Domestico".equals(tipo)) {
                int cantTareasDomesticas = ((Double) mapa.get("cantTareasDomesticas")).intValue();
                robots.add(new RobotDomestico(nombre, energia, numeroSerie, cantTareasDomesticas));
            } else if ("Industrial".equals(tipo)) {
                double kg = ((Double) mapa.get("kg")).doubleValue();
                robots.add(new RobotIndustrial(nombre, energia, numeroSerie, kg));
            }
        }

    } catch (IOException e) {
        System.out.println(e.getMessage());
    }
        return robots;
    }
    public void agregar(Robot robot) throws NumeroSerieInvalidoException{
        if(listaRobot.contains(robot) || robot.getNumeroSerie() < 1){
            throw new NumeroSerieInvalidoException("Ingrese un numero de serie valido/no existente previamente");
        }
        System.out.println(robot);
        listaRobot.add(robot);
    }

    public void eliminar(Robot robot){
        listaRobot.remove(robot);
    }
    
    public List<Robot> getListaRobot() {
        return listaRobot;
    }
    
    private Robot convertirRobot(Robot base) {
    Gson gson = new Gson();
    String json = gson.toJson(base); 

    return switch (base.getTipo()) {
        case "Domestico" ->
            gson.fromJson(json, RobotDomestico.class);

        case "Industrial" ->
            gson.fromJson(json, RobotIndustrial.class);

        default -> base;
    };
}
            
}
