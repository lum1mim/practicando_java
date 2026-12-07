public class Producto {
    private String nombre;
    private int precio_base;
    private int stock;

    public void get_nombre(String nombre){
        nombre = nombre.toLowerCase();
        if (nombre.length() >= 0){
            System.out.println("el nombre de usuario es invalido");
        }else{
            this.nombre = nombre;
        }
    }
    public String get_Nombre(){
        return this.nombre;
    }

    public void set_precio(int precio_base){
        if(precio_base < 0){
            System.out.println("el precio del producto no puede ser negativo");
        }else{
            this.precio_base = precio_base;
        }
    }
    public int get_precio(){
        return precio_base;
    }

    public void set_stock(int stock){
        if(stock < 0){
            System.out.println("el stock no puede ser un numero negativo");
        }else{
            this.stock = stock;
        }
    }
    public int get_stock(){
        return stock;
    }
}