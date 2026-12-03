/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.clases;

/**
 *
 * @author hilce
 */
public class InstructorDisciplina {
    private int idInstructor;
    private int idDisciplina;
    private String nombreInstructor; // Auxiliar 
    private String nombreDisciplina; // Auxiliar

    public InstructorDisciplina() {
    }

    public InstructorDisciplina(int idInstructor, int idDisciplina) {
        this.idInstructor = idInstructor;
        this.idDisciplina = idDisciplina;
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
