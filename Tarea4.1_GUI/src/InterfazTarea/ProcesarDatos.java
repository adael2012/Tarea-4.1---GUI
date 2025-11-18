/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfazTarea;

/**
 *
 * @author adael
 */
public class ProcesarDatos {
    private String nombre;
    private String apellido;
    private String matricula;
    private String cuatrimestre;

    public void capturarDatos(String nombre, String apellido, String matricula, String cuatrimestre) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.matricula = matricula;
        this.cuatrimestre = cuatrimestre;
    }

    public String presentarDatos() {
        return  "Nombre: " + nombre + "\n" +
                "Apellido: " + apellido + "\n" +
                "Matricula: " + matricula + "\n" +
                "Cuatrimestres cursados: " + cuatrimestre;
    }
}
