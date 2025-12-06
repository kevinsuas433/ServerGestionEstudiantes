package model;

import java.io.Serializable;

/*
 * Author: Kevin Suasnavas
 * Fecha: 5-12-2025
 * Version: 1.0
 * Descripción: Esta clase representa el modelo Estudiante con sus atributos básicos,
 * implementando Serializable para permitir su transmisión en la API REST.
 */

public class Estudiante implements Serializable {
    private String cedula;
    private String nombre;
    private String correo;
    private int edad;
    private boolean activo;

    /*
     * Constructor vacío de la clase Estudiante.
     */

    public Estudiante() {  }

    /*
     * Constructor con parámetros de la clase Estudiante.
     * @param cedula Parámetro que define la cédula del estudiante.
     * @param nombre Parámetro que define el nombre del estudiante.
     * @param correo Parámetro que define el correo electrónico del estudiante.
     * @param edad Parámetro que define la edad del estudiante.
     * @param activo Parámetro que define el estado activo/inactivo del estudiante.
     */

    public Estudiante(String cedula, String nombre, String correo, int edad, boolean activo) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.edad = edad;
        this.activo = activo;
    }

    // Getters y Setters
    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public boolean getActivo() {
        return activo;
    }
}
