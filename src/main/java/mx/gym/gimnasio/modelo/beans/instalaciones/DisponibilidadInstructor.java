/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.instalaciones;

/**
 *
 * @author hilce
 */
public class DisponibilidadInstructor {
    private int idDispInstructor;
    private int idInstructor;
    private int idDisciplina;
    private int idHorarioSemanal;
    private boolean disponible;
    private String nombreInstructor;
    private String nombreDisciplina;

    public DisponibilidadInstructor() {
    }

    public DisponibilidadInstructor(int idDispInstructor, int idInstructor,
                   int idDisciplina, int idHorarioSemanal, boolean disponible) {
        this.idDispInstructor = idDispInstructor;
        this.idInstructor = idInstructor;
        this.idDisciplina = idDisciplina;
        this.idHorarioSemanal = idHorarioSemanal;
        this.disponible = disponible;
    }

    public int getIdDispInstructor() {
        return idDispInstructor;
    }

    public void setIdDispInstructor(int idDispInstructor) {
        this.idDispInstructor = idDispInstructor;
    }

    public int getIdInstructor() {
        return idInstructor;
    }

    public void setIdInstructor(int idInstructor) {
        this.idInstructor = idInstructor;
    }

    public int getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina) {
        this.idDisciplina = idDisciplina;
    }

    public int getIdHorarioSemanal() {
        return idHorarioSemanal;
    }

    public void setIdHorarioSemanal(int idHorarioSemanal) {
        this.idHorarioSemanal = idHorarioSemanal;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getNombreInstructor() {
        return nombreInstructor;
    }

    public void setNombreInstructor(String nombreInstructor) {
        this.nombreInstructor = nombreInstructor;
    }

    public String getNombreDisciplina() {
        return nombreDisciplina;
    }

    public void setNombreDisciplina(String nombreDisciplina) {
        this.nombreDisciplina = nombreDisciplina;
    }
}
