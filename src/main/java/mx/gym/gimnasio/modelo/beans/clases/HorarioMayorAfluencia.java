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
public class HorarioMayorAfluencia {
    private int idMayorAfluencia;
    private int idHorarioSemanal;
    private int idSucursal;
    private Date fecha;
    private String nivelAfluencia;
    private Integer asistenciasPromedio;
    private String observaciones;
    private String nombreSucursal;

    public HorarioMayorAfluencia() {
    }

    public HorarioMayorAfluencia(int idMayorAfluencia, int idHorarioSemanal,
                           int idSucursal, Date fecha, String nivelAfluencia,
                           Integer asistenciasPromedio, String observaciones) {
        this.idMayorAfluencia = idMayorAfluencia;
        this.idHorarioSemanal = idHorarioSemanal;
        this.idSucursal = idSucursal;
        this.fecha = fecha;
        this.nivelAfluencia = nivelAfluencia;
        this.asistenciasPromedio = asistenciasPromedio;
        this.observaciones = observaciones;
    }

    public int getIdMayorAfluencia() {
        return idMayorAfluencia;
    }

    public void setIdMayorAfluencia(int idMayorAfluencia) {
        this.idMayorAfluencia = idMayorAfluencia;
    }

    public int getIdHorarioSemanal() {
        return idHorarioSemanal;
    }

    public void setIdHorarioSemanal(int idHorarioSemanal) {
        this.idHorarioSemanal = idHorarioSemanal;
    }

    public int getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(int idSucursal) {
        this.idSucursal = idSucursal;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getNivelAfluencia() {
        return nivelAfluencia;
    }

    public void setNivelAfluencia(String nivelAfluencia) {
        this.nivelAfluencia = nivelAfluencia;
    }

    public Integer getAsistenciasPromedio() {
        return asistenciasPromedio;
    }

    public void setAsistenciasPromedio(Integer asistenciasPromedio) {
        this.asistenciasPromedio = asistenciasPromedio;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getNombreSucursal() {
        return nombreSucursal;
    }

    public void setNombreSucursal(String nombreSucursal) {
        this.nombreSucursal = nombreSucursal;
    }
}
