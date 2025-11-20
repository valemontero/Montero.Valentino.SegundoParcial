/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import exceptions.NumeroSerieInvalidoException;
import java.io.File;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.GestorRobot;
import models.Robot;
import utils.Alerta;

/**
 * FXML Controller class
 *
 * @author Moony
 */
public class ViewController implements Initializable {
    @FXML
    private Button btnAgregar;
    
    @FXML
    private Button btnModificar;
    
    @FXML
    private Button btnEliminar;
    
    @FXML
    private Button btnVerBateriaBaja;
    
    @FXML
    private ListView<Robot> listViewRobot;
    
    private GestorRobot gestorRobot;
    
    private final String archivo = "robots.json";
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.gestorRobot = new GestorRobot();
        if(new File(archivo).exists()){
            this.gestorRobot.cargarDatos(archivo);
            this.actualizarListView();
        }
    }    
    
    @FXML
    private void agregar(ActionEvent a){
        this.abrirFormulario(null);
    }
    
    private void abrirFormulario(Robot robotExistente){
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
            
            Scene scene = new Scene(loader.load());
            
            FormularioController controller = loader.getController();
            
            controller.setRobot(robotExistente);
            
            Stage stage = new Stage();
            
            stage.initModality(Modality.APPLICATION_MODAL);
            
            stage.setScene(scene);
            
            stage.showAndWait();
            
            Robot resultado = controller.getRobot();
            
            if(resultado != null){
                if (robotExistente == null){ 
                    try{
                        gestorRobot.agregar(resultado);
                    } catch(NumeroSerieInvalidoException e){
                        Alerta.generarAlertaError("ERROR", "Error en el numero de serie", e.getMessage());
                    } 
                }
                
                this.actualizarListView();
            }
            
        } catch (Exception e){
            
        }
    }
    @FXML
    private void eliminar(ActionEvent a){
        Robot seleccionado = this.listViewRobot.getSelectionModel().getSelectedItem();
        if(seleccionado != null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar eliminacion");
            alert.setHeaderText("Estas seguro de eliminar al vehiculo seleccionado?");
            alert.setContentText(seleccionado.toString());
            Optional<ButtonType> resultado = alert.showAndWait();
            if(resultado.isPresent() && resultado.get() == ButtonType.OK){
                this.gestorRobot.eliminar(seleccionado);
                this.actualizarListView();
            }
        }
    }
    
    private void actualizarListView(){
        this.listViewRobot.getItems().clear();
        this.listViewRobot.getItems().addAll(this.gestorRobot.getListaRobot());
        this.gestorRobot.guardarDatos(archivo);
    }
    
    @FXML
    private void modificar(ActionEvent a){
        Robot seleccionado = this.listViewRobot.getSelectionModel().getSelectedItem();
        if(seleccionado != null) this.abrirFormulario(seleccionado);
    }
    
     
    
}
