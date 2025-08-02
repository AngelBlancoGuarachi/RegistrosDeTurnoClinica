/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrosturnosclinica;
import java.util.*;
/**
 *
 * @author WHITE
 */
public class GestorTurnos {
    private PriorityQueue<Paciente> cola;
    private HashSet<Paciente> pacientesRegistrados;
    public GestorTurnos() {
        cola = new PriorityQueue<>();
        pacientesRegistrados = new HashSet<>();
    }
    public void agregarPaciente(String nombre, int urgencia) {
        Paciente nuevo = new Paciente(nombre, urgencia);
        if (pacientesRegistrados.contains(nuevo)) {
            System.out.println("paciente ya registrado.");
        } else {
            cola.add(nuevo); 
            pacientesRegistrados.add(nuevo); 
            System.out.println("paciente agregado con exito.");
        }
    }
    public void verProximoPaciente() {
        if (cola.isEmpty()) {
            System.out.println("no hay pacientes en espera.");
        } else {
            System.out.println("proximo paciente: " + cola.peek());
        }
    }
    public void atenderPaciente() {
        if (cola.isEmpty()) {
            System.out.println("no hay pacientes para atender.");
        } else {
            Paciente atendido = cola.poll(); 
            pacientesRegistrados.remove(atendido); 
            System.out.println("atendiendo a: " + atendido);
        }
    }
    public void listarPacientes() {
        if (cola.isEmpty()) {
            System.out.println("no hay pacientes en espera.");
        } else {
            System.out.println("lista de pacientes pendientes:");
            for (Paciente p : cola) {
                System.out.println("- " + p);
            }
        }
    }
}

    

