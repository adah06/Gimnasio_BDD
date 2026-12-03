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
public class Clase {
    private int idClase;
    private int idSucursal;
    private int idDisciplina;
    private int idInstructor;
    private String diaSemana;
    private Time horaInicio;
    private Time horaFin;
    private int cupoMaximo;
    private String nombreSucursal;   // Auxiliar 
    private String nombreDisciplina; // Auxiliar 
    private String nombreInstructor; // Auxiliar 

    public Clase() {
    }

    public Clase(int idClase, int idSucursal, int idDisciplina, 
            int idInstructor, String diaSemana, Time horaInicio, Time horaFin,
            int cupoMaximo) {
        this.idClase = idClase;
        this.idSucursal = idSucursal;
        this.idDisciplina = idDisciplina;
        this.idInstructor = idInstructor;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.cupoMaximo = cupoMaximo;
    }

    public int getIdClase() {
        return idClase;
    }

    public void setIdClase(int idClase) {
        this.idClase = idClase;
    }

    public int getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(int idSucursal) {
        this.idSucursal = idSucursal;
    }

    public int getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina) {
        this.idDisciplina = idDisciplina;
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

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }

    public String getNombreSucursal() {
        return nombreSucursal;
    }

    public void setNombreSucursal(String nombreSucursal) {
        this.nombreSucursal = nombreSucursal;
    }

    public String getNombreDisciplina() {
        return nombreDisciplina;
    }

    public void setNombreDisciplina(String nombreDisciplina) {
        this.nombreDisciplina = nombreDisciplina;
    }

    public String getNombreInstructor() {
        return nombreInstructor;
    }

    public void setNombreInstructor(String nombreInstructor) {
        this.nombreInstructor = nombreInstructor;
    }
    
    @Override
    public String toString() {
        return idClase + " - " + (nombreDisciplina != null ? nombreDisciplina :
                "Clase") + " (" + diaSemana + " " + horaInicio + ")";
    }
}
