/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.instalaciones;

/**
 *
 * @author hilce
 */
public class Encargado {
    private int idEncargado;
    private int idSucursal;
    private String nombreCompleto;
    private String datosContacto;
    private String nombreSucursal;

    public Encargado() {
    }

    public Encargado(int idEncargado, int idSucursal, String nombreCompleto,
                     String datosContacto) {
        this.idEncargado = idEncargado;
        this.idSucursal = idSucursal;
        this.nombreCompleto = nombreCompleto;
        this.datosContacto = datosContacto;
    }

    public int getIdEncargado() {
        return idEncargado;
    }

    public void setIdEncargado(int idEncargado) {
        this.idEncargado = idEncargado;
    }

    public int getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(int idSucursal) {
        this.idSucursal = idSucursal;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDatosContacto() {
        return datosContacto;
    }

    public void setDatosContacto(String datosContacto) {
        this.datosContacto = datosContacto;
    }

    public String getNombreSucursal() {
        return nombreSucursal;
    }

    public void setNombreSucursal(String nombreSucursal) {
        this.nombreSucursal = nombreSucursal;
    }
    
    @Override
    public String toString() { 
        return idEncargado + " - " + nombreCompleto;
    }
}
