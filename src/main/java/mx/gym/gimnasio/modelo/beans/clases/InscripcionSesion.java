/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.clases;

import java.sql.Timestamp;

/**
 *
 * @author hilce
 */
public class InscripcionSesion {
    private int idSocio;
    private int idSesion;
    private Timestamp fechaInscripcion;
    private String nombreSocio; 
    private String descripcionSesion;

    public InscripcionSesion() {
    }

    public InscripcionSesion(int idSocio, int idSesion,
                             Timestamp fechaInscripcion) {
        this.idSocio = idSocio;
        this.idSesion = idSesion;
        this.fechaInscripcion = fechaInscripcion;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public int getIdSesion() {
        return idSesion;
    }

    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }

    public Timestamp getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(Timestamp fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public String getNombreSocio() {
        return nombreSocio;
    }

    public void setNombreSocio(String nombreSocio) {
        this.nombreSocio = nombreSocio;
    }

    public String getDescripcionSesion() {
        return descripcionSesion;
    }

    public void setDescripcionSesion(String descripcionSesion) {
        this.descripcionSesion = descripcionSesion;
    }
}
