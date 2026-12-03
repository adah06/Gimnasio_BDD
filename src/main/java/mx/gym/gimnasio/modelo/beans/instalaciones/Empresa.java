/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.instalaciones;

/**
 *
 * @author hilce
 */
public class Empresa {
    private int idEmpresa;
    private String nombre;
    private int anioInicio;

    public Empresa() {
    }

    public Empresa(int idEmpresa, String nombre, int anioInicio) {
        this.idEmpresa = idEmpresa;
        this.nombre = nombre;
        this.anioInicio = anioInicio;
    }

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAnioInicio() {
        return anioInicio;
    }

    public void setAnioInicio(int anioInicio) {
        this.anioInicio = anioInicio;
    }
    
    @Override
    public String toString() { 
        return idEmpresa + " - " + nombre; 
    }
}
