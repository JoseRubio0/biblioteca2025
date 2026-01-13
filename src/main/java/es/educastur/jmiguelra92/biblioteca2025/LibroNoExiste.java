package es.educastur.jmiguelra92.biblioteca2025;

public class LibroNoExiste extends Exception {

    public LibroNoExiste(String cadena) {
        super(cadena); //Llama al constructor de Exception y le pasa el contenido
    }
}
