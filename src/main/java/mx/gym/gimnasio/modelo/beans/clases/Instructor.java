/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.clases;

/**
 *
 * @author hilce
 */
public class Instructor {
    private int idInstructor;
    private int idSucursalBase;
    private int idEncargado;
    private String nombreCompleto;
    private String nombreEncargado;    //Auxiliar
    private String nombreSucursalBase; // Auxiliar

    public Instructor() {
    }

    public Instructor(int idInstructor, int idSucursalBase,
            String nombreCompleto) {
        this.idInstructor = idInstructor;
        this.idSucursalBase = idSucursalBase;
        this.nombreCompleto = nombreCompleto;
    }

    public int getIdInstructor() {
        return idInstructor;
    }

    public void setIdInstructor(int idInstructor) {
        this.idInstructor = idInstructor;
    }

    public int getIdSucursalBase() {
        return idSucursalBase;
    }

    public void setIdSucursalBase(int idSucursalBase) {
        this.idSucursalBase = idSucursalBase;
    }

    public int getIdEncargado() {
        return idEncargado;
    }

    public void setIdEncargado(int idEncargado) {
        this.idEncargado = idEncargado;
    }
    
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getNombreEncargado() {
        return nombreEncargado;
    }

    public void setNombreEncargado(String nombreEncargado) {
        this.nombreEncargado = nombreEncargado;
    }
    
    public String getNombreSucursalBase() {
        return nombreSucursalBase;
    }

    public void setNombreSucursalBase(String nombreSucursalBase) {
        this.nombreSucursalBase = nombreSucursalBase;
    }
    
    @Override
    public String toString() {
        return idInstructor + " - " + nombreCompleto;
    }
}
