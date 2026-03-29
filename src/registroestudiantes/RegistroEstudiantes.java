/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registroestudiantes;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class RegistroEstudiantes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Creación de la colección (diccionario)
        HashMap<String, Double> estudiantes = new HashMap<>();

        // 2. Agregar datos
        estudiantes.put("Emilia Jimenez", 10.0);
        estudiantes.put("Susan Perez", 9.8);
        estudiantes.put("Roberto Sanchez", 8.6);
        estudiantes.put("Luis Rodriguez", 7.5);
        estudiantes.put("Mateo Garcia", 9.0); 

        // 3. Mostrar la información almacenada
        System.out.println("===== REGISTRO DE ESTUDIANTES =====");
        for (Map.Entry<String, Double> entrada : estudiantes.entrySet()) {
            System.out.println("Estudiante: " + entrada.getKey() +
                               " | Nota: " + entrada.getValue());
        }

        // 4. Operación básica: buscar un estudiante
        Scanner sc = new Scanner(System.in);
        System.out.println("\nIngrese el nombre del estudiante a buscar:");
        String nombre = sc.nextLine();

        if (estudiantes.containsKey(nombre)) {
            System.out.println("Nota de " + nombre + ": " + estudiantes.get(nombre));
        } else {
            System.out.println("Estudiante no encontrado.");
        }

        sc.close();
    }
}
    
    

