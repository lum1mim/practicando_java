public class Instagram {
    
    public static void main(String[] args) {
        crearPublicacion();
    }

    static void crearPublicacion(){
        Publicacion publicacion_ja = new Publicacion(id: "1", autor: "holahola");
        System.out.println("el nombre del autor es"+publicacion_ja.getAutor() );
    }
}

//que es un cosntructor
//es el metodo que inicializa la clase
//osea le permite a la clase nacer 
// - privado, + publico, # protegido
// que chuhca era un getter y un setter
// setter comportamiento publico que permite no se que hacer llamen a dios