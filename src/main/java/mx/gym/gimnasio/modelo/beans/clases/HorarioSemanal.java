/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.clases;

import java.sql.Time;

/**
 *
 * @author hilce
 */
public class HorarioSemanal {
    private int idHorarioSemanal;
    private int idSucursal;
    private Integer idClase; // Puede ser NULL en SQL
    private int idInstructor;
    private String diaSemana;
    private Time horaInicio;
    private Time horaFin;
    private String nombreSucursal;
    private String nombreInstructor;

    public HorarioSemanal() {
    }

    public HorarioSemanal(int idHorarioSemanal, int idSucursal, Integer idClase,
            int idInstructor, String diaSemana, Time horaInicio, Time horaFin) {
        this.idHorarioSemanal = idHorarioSemanal;
        this.idSucursal = idSucursal;
        this.idClase = idClase;
        this.idInstructor = idInstructor;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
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

    public Integer getIdClase() {
        return idClase;
    }

    public void setIdClase(Integer idClase) {
        this.idClase = idClase;
    }

    public int getIdInstructor() {
        return idInstructor;
    }

    public void setIdInstructor(int idInstructor) {
        this.idInstructor = idInstructor;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }

    public Time getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Time horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Time getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Time horaFin) {
        this.horaFin = horaFin;
    }

    public String getNombreSucursal() {
        return nombreSucursal;
    }

    public void setNombreSucursal(String nombreSucursal) {
        this.nombreSucursal = nombreSucursal;
    }

    public String getNombreInstructor() {
        return nombreInstructor;
    }

    public void setNombreInstructor(String nombreInstructor) {
        this.nombreInstructor = nombreInstructor;
    }
    
    @Override
    public String toString() {
        return "#" + idHorarioSemanal + " - " + diaSemana + " " + horaInicio;
    }
}
