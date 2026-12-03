/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.clases;

import java.sql.Date;

/**
 *
 * @author hilce
 */
public class Sesion {
    private int idSesion;
    private int idClase;
    private Date fechaSesion;
    private String descripcionClase; // Auxiliar

    public Sesion() {
    }

    public Sesion(int idSesion, int idClase, Date fechaSesion) {
        this.idSesion = idSesion;
        this.idClase = idClase;
        this.fechaSesion = fechaSesion;
    }

    public int getIdSesion() {
        return idSesion;
    }

    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }

    public int getIdClase() {
        return idClase;
    }

    public void setIdClase(int idClase) {
        this.idClase = idClase;
    }

    public Date getFechaSesion() {
        return fechaSesion;
    }

    public void setFechaSesion(Date fechaSesion) {
        this.fechaSesion = fechaSesion;
    }

    public String getDescripcionClase() {
        return descripcionClase;
    }

    public void setDescripcionClase(String descripcionClase) {
        this.descripcionClase = descripcionClase;
    }
    
    @Override
    public String toString() {
        return "Sesión #" + idSesion + " - " + fechaSesion;
    }
}
