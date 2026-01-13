package es.educastur.jmiguelra92.biblioteca2025;

public class LibroNoDisponible extends Exception{
    public LibroNoDisponible(String cadena){
        super(cadena); //Llama al constructor de Exception y le pasa el contenido
    }
}
