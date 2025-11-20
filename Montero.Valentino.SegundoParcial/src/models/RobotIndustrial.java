/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Moony
 */
public class RobotIndustrial extends Robot{
    private double kg;
    public RobotIndustrial(String nombre, int energia, int numeroSerie, double kg) {
        super("Industrial",nombre, energia, numeroSerie);
        this.kg = kg;
    }

    public double getKg() {
        return kg;
    }


    public void setKg(double kg) {
        this.kg = kg;
    }
    
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RobotIndustrial - ");
        sb.append(super.toString());
        sb.append(", pesoEnKg = ").append(this.kg);
        return sb.toString();
    }
}
