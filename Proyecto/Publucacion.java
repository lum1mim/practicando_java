package Proyecto;

import java.util.Scanner;

public class Publucacion {
    public static void main(String[] args) {
        MostrarMenu();
    }

    static void MostrarMenu(){
        String opcion_menu();
        boolean Mostar_menu = true;

        Scanner respuesta = new Scanner(System.in);
        
        while (Mostar_menu) {
            System.out.println("1. Crear publicacion");
            System.out.println("2. Listar feed Completo");
            System.out.println("3. Interactuar con una publicacion");
            System.out.println("4. filtrar publicaciones por tipo");
            System.out.println("5. salir del sistema");
            System.out.println("elije una de las opciones del menu... ");
            opcion_menu = respuesta.nextLine();

            switch (opcion_menu) {
                case "1":
                    Mostrar_sub_menu();
                    break;
                case "2":

                case "3":

                case "4":

                case "5":

                case "6":
            
                default:
                    break;
            }
            
        }
    }
    static void Mostrar_sub_menu(){
            String opcion();
            boolean ver = true;

            Scanner eleccion = new Scanner(System.in);

            System.out.println("1. Historia");
            System.out.println("2. Reel");
            System.out.println("3. post");
            System.out.println("4. volver");
            opcion = eleccion.nextLine();
            switch (opcion) {
                case "1":
                    
                    break;
            
                default:
                    break;
            }
        }
}
