public class Publicacion {
    private String id;
    private String autor;
    private String FechaDeCreacion;
    private int likes;
    protected boolean EstaActiva;

    Publicacion(String id, String autor){
        this.id = id;
        this.autor = autor;
        this.likes = 0;
    }

    void setAutor(String nombre){
        if(nombre.length() > 20){
            System.out.println("el nombre no puede exceder los 20 caracteres");
        }else{this.autor = nombre;}
    }

    public String getAutor(){
        return this.autor;
    }

    public void darLike(){
        //this.likes = this.likes +1;
        this.likes += 1;
    }

    public int getLikes (){
        return this.likes
    }

}

//obj indentificar cual de mis clases debiese tener metodo constructor y que atributos debiesen nacer con ella