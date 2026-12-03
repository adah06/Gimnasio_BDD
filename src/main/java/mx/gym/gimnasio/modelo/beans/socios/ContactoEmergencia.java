/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.socios;

/**
 *
 * @author hilce
 */
public class ContactoEmergencia {
    private int idSocio;
    private String telefono;
    private String nombre;

    public ContactoEmergencia() {
    }

    public ContactoEmergencia(int idSocio, String telefono, String nombre) {
        this.idSocio = idSocio;
        this.telefono = telefono;
        this.nombre = nombre;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public String toString() {
        return nombre + " (" + telefono + ")";
    }
}
