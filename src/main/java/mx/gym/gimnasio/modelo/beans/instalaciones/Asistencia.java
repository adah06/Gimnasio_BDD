/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.instalaciones;

import java.sql.Time;
import java.sql.Date;

/**
 *
 * @author hilce
 */
public class Asistencia {
    private int idAsistencia;
    private int idSocio;
    private int idSucursal;
    private Date fechaIngreso;
    private Time horaIngreso;
    private String nombreSocio;    // Auxiliar
    private String nombreSucursal; // Auxiliar

    public Asistencia() {
    }

    public Asistencia(int idAsistencia, int idSocio, int idSucursal, Date fechaIngreso, Time horaIngreso) {
        this.idAsistencia = idAsistencia;
        this.idSocio = idSocio;
        this.idSucursal = idSucursal;
        this.fechaIngreso = fechaIngreso;
        this.horaIngreso = horaIngreso;
    }

    public int getIdAsistencia() {
        return idAsistencia;
    }

    public void setIdAsistencia(int idAsistencia) {
        this.idAsistencia = idAsistencia;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public int getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(int idSucursal) {
        this.idSucursal = idSucursal;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Time getHoraIngreso() {
        return horaIngreso;
    }

    public void setHoraIngreso(Time horaIngreso) {
        this.horaIngreso = horaIngreso;
    }

    public String getNombreSocio() {
        return nombreSocio;
    }

    public void setNombreSocio(String nombreSocio) {
        this.nombreSocio = nombreSocio;
    }

    public String getNombreSucursal() {
        return nombreSucursal;
    }

    public void setNombreSucursal(String nombreSucursal) {
        this.nombreSucursal = nombreSucursal;
    }
}
