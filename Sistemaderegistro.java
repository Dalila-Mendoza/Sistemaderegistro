
package com.mycompany.sistemaderegistro;
import java.util.ArrayList;
import java.util.Scanner;

public class Sistemaderegistro {

    public static void main(String[] args) {
    ArrayList<String> listaAlumnos = new ArrayList<>();
    Scanner entrada = new Scanner(System.in);
    
    System.out.println("- Sistema de registro -");
    
    System.out.print("Ingrese  el nombre del alumno (o 'salir' para terminar): ");
    
while (true){
    
    System.out.println("Ingrese el nombre del alumno ");
    String nombre = entrada.nextLine();
if (nombre.equalsIgnoreCase("Salir")){
    
break;
}
listaAlumnos.add(nombre);
System.out.println(" Alumno '" + nombre + "' agregado.");
 }
System.out.println("\n-Muestre la lista de alumnos registrados-");

 if (listaAlumnos .isEmpty())
     
 {System.out.println("No hay alumnos agregrados.");
 
 } else{for(int i = 0; i< listaAlumnos.size();i++)
     
 { System.out.println((i + 1)+ "." + listaAlumnos.get(i));
 
 entrada.close ();
    
    }
   }
  }
}

 
