/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Moony
 */
public abstract class Robot {
    protected String tipo;
    protected String nombre;
    protected int energia;
    protected int numeroSerie;

    public Robot(){
        
    }
    public Robot(String tipo, String nombre, int energia, int numeroSerie) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.energia = energia;
        this.numeroSerie = numeroSerie;
    }

    public String getTipo() {
        return tipo;
    }

    
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 17 * hash + this.numeroSerie;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        final Robot other = (Robot) obj;
        return this.numeroSerie == other.numeroSerie;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("nombre = ").append(nombre);
        sb.append(", energia = ").append(energia);
        sb.append(", numeroSerie = ").append(numeroSerie);
        return sb.toString();
    }

    public int getEnergia() {
        return this.energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getNumeroSerie() {
        return this.numeroSerie;
    }

    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }
    
}
