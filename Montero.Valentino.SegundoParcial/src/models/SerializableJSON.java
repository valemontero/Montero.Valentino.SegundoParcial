/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package models;

import java.util.List;

/**
 *
 * @author Moony
 */
public interface SerializableJSON<T> {
    void guardarDatos(String archivo);
    void cargarDatos(String archivo);
}
