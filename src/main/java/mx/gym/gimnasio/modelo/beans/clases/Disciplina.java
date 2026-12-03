/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.beans.clases;

/**
 *
 * @author hilce
 */
public class Disciplina {
    private int idDisciplina;
    private String nombre;

    public Disciplina() {
    }

    public Disciplina(int idDisciplina, String nombre) {
        this.idDisciplina = idDisciplina;
        this.nombre = nombre;
    }

    public int getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina) {
        this.idDisciplina = idDisciplina;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public String toString() {
        return idDisciplina + " - " + nombre;
    }
}
