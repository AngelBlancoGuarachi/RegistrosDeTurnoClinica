/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrosturnosclinica;
import java.util.Scanner;
/**
 *
 * @author WHITE
 */
public class RegistrosTurnosClinica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorTurnos gestor = new GestorTurnos();
        int opcion;
        do {
            System.out.println("\nMENU CLINICA: ");
            System.out.println("1. sgregar paciente");
            System.out.println("2. ver prOximo paciente");
            System.out.println("3. atender paciente");
            System.out.println("4. ver lista de pacientes");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); 
            switch (opcion) {
                case 1:
                    System.out.print("ingrese nombre del paciente: ");
                    String nombre = scanner.nextLine();
                    System.out.print("ingrese urgencia (1 = alta, 5 = baja): ");
                    int urgencia = scanner.nextInt();
                    scanner.nextLine();
                    gestor.agregarPaciente(nombre, urgencia);
                    break;
                case 2:
                    gestor.verProximoPaciente();
                    break;
                case 3:
                    gestor.atenderPaciente();
                    break;
                case 4:
                    gestor.listarPacientes();
                    break;
                case 0:
                    System.out.println("saliendo del sistema...");
                    break;

                default:
                    System.out.println("opcion no valida.");
            }

        } while (opcion != 0); 
    }
}

        // TODO code application logic here
    
    

