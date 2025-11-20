/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import exceptions.CamposVaciosException;
import exceptions.NivelEnergiaInvalidoException;
import exceptions.NumeroSerieInvalidoException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import models.Robot;
import models.RobotDomestico;
import models.RobotIndustrial;
import utils.Alerta;

/**
 * FXML Controller class
 *
 * @author Moony
 */
public class FormularioController implements Initializable {
    
    @FXML
    private ComboBox<String> comboRobot;
    
    @FXML
    private TextField txtNombre;
    
    @FXML
    private TextField txtEnergia;
    
    @FXML
    private TextField txtNumeroSerie;
    
    @FXML
    private Label lblCampoEspecifico;
    
    @FXML
    private TextField txtCampoEspecifico;
    
    @FXML
    private Button btnCancelar;
   
    private boolean confirmado;
    
    private Robot robot;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        comboRobot.getItems().addAll("Domestico", "Industrial");
    }    
    
    public Robot getRobot(){
        return this.confirmado ? this.robot : null;
    }
    
    public void setRobot(Robot robot){
        this.robot = robot;
        if(this.robot != null){
            if (robot instanceof RobotDomestico robotDomestico) {
                comboRobot.setValue("Domestico");
                
                int cantTareasDomesticas = robotDomestico.getCantTareasDomesticas();
                this.txtCampoEspecifico.setText(String.valueOf(cantTareasDomesticas));
            } else if (robot instanceof RobotIndustrial robotIndustrial) {
                comboRobot.setValue("Industrial");
                
                double kg = robotIndustrial.getKg();
                this.txtCampoEspecifico.setText(String.valueOf(kg));
            }
            this.comboRobot.setDisable(true);
            this.txtNombre.setText(robot.getNombre());
            this.txtEnergia.setText(String.valueOf(robot.getEnergia()));
            this.txtNumeroSerie.setText(String.valueOf(robot.getNumeroSerie()));
            this.txtNumeroSerie.setDisable(true);
            
            this.setearTipo();
        }
    }
    
    
    private void setearTipo(){
        String tipo = comboRobot.getValue();
        if (tipo == null) return;
        System.out.println(tipo);

        switch (tipo) {
            case "Domestico":
                this.lblCampoEspecifico.setText("Cantidad de tareas domesticas: ");
                this.lblCampoEspecifico.setVisible(true);
                this.txtCampoEspecifico.setVisible(true);
                break;
            case "Industrial":
                this.lblCampoEspecifico.setText("Peso (en kg):  ");
                this.lblCampoEspecifico.setVisible(true);
                this.txtCampoEspecifico.setVisible(true);
                break;
        }
    }
    
    @FXML
    private void aplicarTipo(){
        this.setearTipo();
    }
    
    @FXML
    private void aceptar(ActionEvent a){
        String tipo = this.comboRobot.getValue();
        String nombre = this.txtNombre.getText();
        String nivelEnergia = this.txtEnergia.getText();
        String numeroSerie = this.txtNumeroSerie.getText();
        String campoEspecifico = this.txtCampoEspecifico.getText();
        try{
            validarCampos(tipo, nombre, nivelEnergia, numeroSerie, campoEspecifico);
            int nivelEnergiaInt = Integer.parseInt(nivelEnergia);
            int numeroSerieInt = Integer.parseInt(numeroSerie); 
            if(this.robot == null){
                switch(tipo){
                    case "Domestico" -> this.robot = new RobotDomestico(nombre, nivelEnergiaInt, numeroSerieInt, Integer.parseInt(campoEspecifico));
                    case "Industrial" -> this.robot = new RobotIndustrial(nombre, nivelEnergiaInt, numeroSerieInt, Double.parseDouble(campoEspecifico));
                }
            } else {
                this.robot.setNombre(nombre);
                this.robot.setEnergia(nivelEnergiaInt);
                this.robot.setNumeroSerie(numeroSerieInt);
                switch(comboRobot.getValue()){
                    case "Domestico" -> ((RobotDomestico) this.robot).setCantTareasDomesticas(Integer.parseInt(campoEspecifico));
                    case "Industrial" -> ((RobotIndustrial) this.robot).setKg(Double.parseDouble(campoEspecifico));
                }
            }
            
            this.confirmado = true;
            this.cerrarVentana();
            
        } catch (CamposVaciosException e){
            Alerta.generarAlertaError("ERROR", "Error en campos", e.getMessage());
        } catch (NivelEnergiaInvalidoException e){
            Alerta.generarAlertaError("Error", "Error en el nivel de energia", e.getMessage());
        } catch (NumberFormatException e){
            Alerta.generarAlertaError("ERROR", e.getMessage(), "Ingresa formatos correctos");
        
        }
    }
    
    private void validarCampos(String tipo, String nombre, String nivelEnergia, String numeroSerie, String campoEspecifico) 
        throws CamposVaciosException, NivelEnergiaInvalidoException {
        
        if(nombre.isEmpty() || nivelEnergia.isEmpty() || numeroSerie.isEmpty() || campoEspecifico.isEmpty() || tipo == null){
            throw new CamposVaciosException("Debes rellenar todos los campos");
        }
        
        if(Integer.parseInt(nivelEnergia) < 0 || Integer.parseInt(nivelEnergia) > 100){
            throw new NivelEnergiaInvalidoException("Ingrese nivel de energia valido, rango 0 a 100");
        }
    }

    @FXML
    private void cancelar(ActionEvent a){
        
        this.cerrarVentana();
    }
    
    private void cerrarVentana(){
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }
    
}
