/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrosturnosclinica;

/**
 *
 * @author WHITE
 */
public class Paciente implements Comparable<Paciente> {
    private String nombre;
    private int urgencia;
    public Paciente(String nombre, int urgencia) {
        this.nombre = nombre;
        this.urgencia = urgencia;
    }
    public String getNombre() {
        return nombre;
    }
    public int getUrgencia() {
        return urgencia;
    }
    @Override
    public int compareTo(Paciente otro) {
        return Integer.compare(this.urgencia, otro.urgencia);
    }
    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Urgencia: " + urgencia;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Paciente)) return false;
        Paciente paciente = (Paciente) o;
        return nombre.equalsIgnoreCase(paciente.nombre); 
    }
    @Override
    public int hashCode() {
        return nombre.toLowerCase().hashCode();
    }
}
 
    

