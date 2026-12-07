import java.util.Scanner;

public class Main{
    public static void main(String[]args){
    Mostrar_menu();
}
static void Mostrar_menu(){

    String opcion_menu;
    boolean mantener_menu = true;

    Producto nuevo_producto = new Producto();
    
    Scanner respuesta = new Scanner(System.in);

    while (mantener_menu) {
        System.out.println("Tienda de videojuegos");
        System.out.println("1. Registrar producto");
        System.out.println("2. listar inventario");
        System.out.println("3. buscar producto por nombre");
        System.out.println("4. vender producto");
        System.out.println("5. resumen del inventario");
        System.out.println("6. Salir");
        System.out.println("seleccione una opcion: ");
        opcion_menu = respuesta.nextLine();
        
        switch (opcion_menu) {
            case "1":
                registrar_producto();
                break;
            case "2":

            case "3":

            case "4":

            case "5":

            case "6":

            default:
                System.out.println("por favor elija una opcion valida");
                continue;
        }
    }
}
    static void registrar_producto(){

    }
}