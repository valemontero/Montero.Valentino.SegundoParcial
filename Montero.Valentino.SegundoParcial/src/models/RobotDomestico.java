/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Moony
 */
public class RobotDomestico extends Robot{
    private int cantTareasDomesticas;
    public RobotDomestico(String nombre, int energia, int numeroSerie, int cantTareasDomesticas) {
        super("Domestico",nombre, energia, numeroSerie);
        this.cantTareasDomesticas = cantTareasDomesticas;
    }
    public int getCantTareasDomesticas() {
        return this.cantTareasDomesticas;
    }

    public void setCantTareasDomesticas(int cantTareasDomesticas) {
        this.cantTareasDomesticas = cantTareasDomesticas;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RobotDomestico - ");
        sb.append(super.toString());
        sb.append(", cantTareasDomesticas = ").append(this.cantTareasDomesticas);
        return sb.toString();
    }
    
}
