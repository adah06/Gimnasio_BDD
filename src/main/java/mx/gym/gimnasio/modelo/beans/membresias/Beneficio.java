/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.membresias;

/**
 *
 * @author hilce
 */
public class Beneficio {
    private int idBeneficio;
    private String nombre;

    public Beneficio() {
    }

    public Beneficio(int idBeneficio, String nombre) {
        this.idBeneficio = idBeneficio;
        this.nombre = nombre;
    }

    public int getIdBeneficio() {
        return idBeneficio;
    }

    public void setIdBeneficio(int idBeneficio) {
        this.idBeneficio = idBeneficio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public String toString() {
        return idBeneficio + " - " + nombre;
    }
}
