package es.educastur.jmiguelra92.biblioteca2025;

import com.sun.jdi.ShortType;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Biblioteca2025 {

    private static ArrayList<Libro> libros = new ArrayList();
    private static ArrayList<Usuario> usuarios = new ArrayList();
    private static ArrayList<Prestamo> prestamos = new ArrayList();
    private static ArrayList<Prestamo> prestamosHist = new ArrayList();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        cargaDatos();
        menuPrincipal();
    }

    /**
     *
     * Metodo para pre-cargar datos al programa
     *
     */
    public static void cargaDatos() {
        libros.add(new Libro("1-11", "El Hobbit", "JRR Tolkien", "Aventuras", 3));
        libros.add(new Libro("1-22", "El Silmarillon", "JRR Tolkien", "Aventuras", 3));
        libros.add(new Libro("1-33", "El Medico", "N. Gordon", "Aventuras", 4));
        libros.add(new Libro("1-44", "Chaman", "N. Gordon", "Aventuras", 3));
        libros.add(new Libro("1-55", "Momo", "M. Ende", "Aventuras", 2));
        libros.add(new Libro("1-66", "Paraiso inhabitado", "A.M.Matute", "Aventuras", 2));
        libros.add(new Libro("1-77", "Olvidado Rey Gudu", "A.M.Matute", "Aventuras", 0));
        libros.add(new Libro("1-88", "El ultimo barco", "D.Villar", "Novela Negra", 3));
        libros.add(new Libro("1-99", "Ojos de agua", "D.Villar", "Novela Negra", 0));

        usuarios.add(new Usuario("11", "Ana", "ana@email.com", "621111111"));
        usuarios.add(new Usuario("22", "David", "david@email.com", "622222222"));
        usuarios.add(new Usuario("33", "Bea", "bea@email.com", "623333333"));
        usuarios.add(new Usuario("44", "Lucas", "lucas@email.com", "624444444"));
        usuarios.add(new Usuario("55", "Carlota", "carlota@email.com", "625555555"));
        usuarios.add(new Usuario("66", "Juan", "juan@email.com", "626666666"));

        LocalDate hoy = LocalDate.now();
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(0), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(0), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(1), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(2), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(3), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(6), usuarios.get(4), hoy, hoy.plusDays(2)));
        prestamos.add(new Prestamo(libros.get(6), usuarios.get(1), hoy, hoy.plusDays(5)));
    }

    /**
     *
     * Menu principal
     *
     */
    private static void menuPrincipal() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t MENU DE OPCIONES");
            System.out.println("\t\t\t 1.Gestion de libros");
            System.out.println("\t\t\t 2.Gestion de usuarios");
            System.out.println("\t\t\t 3.Gestion de prestamos");
            System.out.println("\t\t\t 4.Listados");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    menuLibros();
                    break;
                case 2:
                    menuUsuarios();
                    break;
                case 3:
                    menuPrestamos();
                    break;
                case 4:
                    menuListados();
                    break;

            }
        } while (opcion != 9);

    }

    private static void menuLibros() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t MENU DE OPCIONES");
            System.out.println("\t\t\t 1.Añadir libro");
            System.out.println("\t\t\t 2.Listado de libros");
            System.out.println("\t\t\t 3.Modificar libros");
            System.out.println("\t\t\t 4.Eliminar libros");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    nuevoLibro();
                    break;
                case 2:
                    listaLibros();
                    break;
                case 3:
                    modificaLibro();
                    break;
                case 4:
                    borrarLibro();
                    break;

            }
        } while (opcion != 9);

    }

    /**
     *
     * Menu de usuarios
     *
     */
    private static void menuUsuarios() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t MENU DE OPCIONES");
            System.out.println("\t\t\t 1.Añadir usuario");
            System.out.println("\t\t\t 2.Listado de usuarios");
            System.out.println("\t\t\t 3.Modificar usuarios");
            System.out.println("\t\t\t 4.Eliminar usuario");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    nuevoUsuario();
                    break;
                case 2:
                    listaUsuarios();
                    break;
                case 3:
                    modificaUsuario();
                    break;
                case 4:
                    borrarUsuario();
                    break;

            }
        } while (opcion != 9);

    }

    /**
     *
     * Menu de prestamos
     *
     */
    private static void menuPrestamos() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t MENU DE OPCIONES");
            System.out.println("\t\t\t 1.Prestamo");
            System.out.println("\t\t\t 2.Prorrogar un prestamo");
            System.out.println("\t\t\t 3.Lista de prestamos");
            System.out.println("\t\t\t 4.Devolucion");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    nuevoPrestamo();
                    break;
                case 2:
                    prorrogaPrest();
                    break;
                case 3:
                    listaPrestamos();
                    break;
                case 4:
                    devolucion();
                    break;

            }
        } while (opcion != 9);

    }

    /**
     *
     * Menu de listados
     *
     */
    private static void menuListados() {
        int opcion;
        do {
            System.out.println("\n\n\n\n\n\t\t\t MENU DE OPCIONES");
            System.out.println("\t\t\t 1.Lista de Libros");
            System.out.println("\t\t\t 2.Lista de Usuarios");
            System.out.println("\t\t\t 3.Lista de prestamos");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    listaLibros();
                    break;
                case 2:
                    listaUsuarios();
                    break;
                case 3:
                    listaPrestamos();
                    break;
            }
        } while (opcion != 9);

    }

    /**
     *
     * Metodo para crear un nuevo libro
     *
     */
    private static void nuevoLibro() {
        System.out.print("Introduce un ISBN: ");
        String isbn = sc.next();

        System.out.print("Introduce un titulo: ");
        String titulo = sc.nextLine();

        System.out.print("Introduce un autor: ");
        String autor = sc.nextLine();

        System.out.print("Introduce genero: ");
        String genero = sc.nextLine();

        System.out.print("Introduce el numero de ejemplares: ");
        int ejemplares = sc.nextInt();

        libros.add(new Libro(isbn, titulo, autor, genero, ejemplares));
    }

    /**
     *
     * Metodo para imprimir la lista de libros
     *
     */
    private static void listaLibros() {
        for (Libro l : libros) {
            System.out.println(l);
        }
    }

    /**
     *
     * Metodo para modificar libros
     *
     */
    private static void modificaLibro() {
        System.out.println("Teclea el ISBN del libro a modificar");
        String isbn = sc.next();
        int p = buscaIsbn(isbn);
        if (p == -1) {
            System.out.println("El libro " + isbn + " no existe en la biblioteca");
        } else {
            System.out.println("Introduce el ISBN del libro: ");
            isbn = sc.next();
            System.out.println("Introduce el titulo: ");
            String titulo = sc.nextLine();
            System.out.println("Introduce el autor: ");
            String autor = sc.nextLine();
            System.out.println("Introduce el genero: ");
            String genero = sc.nextLine();
            System.out.println("Introduce los ejemplares: ");
            int ejemplares = sc.nextInt();
            libros.get(p).setIsbn(isbn);
            libros.get(p).setTitulo(titulo);
            libros.get(p).setAutor(autor);
            libros.get(p).setGenero(genero);
            libros.get(p).setEjemplares(ejemplares);
            System.out.println("Datos del ibro modificados con exito");
        }

    }

    /**
     *
     * Metodo para borrar libros
     *
     */
    public static void borrarLibro() {
        System.out.print("\nIntroduce el ISBN del libro a borrar: ");
        String isbn = sc.next();
        int p = buscaIsbn(isbn);
        if (p == -1) {
            System.out.println("Ese libro no existe en la biblioteca");
        } else {
            libros.remove(p);
            System.out.println("El libro ha sido eliminado");
        }
    }

    /**
     *
     * Metodo para crear un nuevo libro
     *
     */
    private static void nuevoUsuario() {
        System.out.print("Introduce un DNI: ");
        String dni = sc.next();

        System.out.print("Introduce un nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Introduce un email: ");
        String email = sc.next();

        System.out.print("Introduce un telefono: ");
        String telefono = sc.next();

        usuarios.add(new Usuario(dni, nombre, email, telefono));
        System.out.println("Usuario añadido con exito");
    }

    /**
     *
     * Metodo para imprimir la lista de usuarios
     *
     */
    private static void listaUsuarios() {
        System.out.println("");
        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }

    /**
     *
     * Metodo para modificar usuarios
     *
     */
    private static void modificaUsuario() {
        System.out.println("Teclea el DNI del usuario a modificar");
        String dni = sc.next();
        int p = buscaDni(dni);
        if (p == -1) {
            System.out.println("El usuario con DNI " + dni + " no existe en la biblioteca");
        } else {
            System.out.print("Introduce un DNI: ");
            dni = sc.next();

            System.out.print("Introduce un nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Introduce un email: ");
            String email = sc.next();

            System.out.print("Introduce un telefono: ");
            String telefono = sc.next();

            usuarios.get(p).setDni(dni);
            usuarios.get(p).setNombre(nombre);
            usuarios.get(p).setEmail(email);
            usuarios.get(p).setTelefono(telefono);
            System.out.println("Usuario modificado con exito");

        }

    }

    /**
     *
     * Metodo para borrar usuarios
     *
     */
    public static void borrarUsuario() {
        System.out.print("\nIntroduce el DNI del usuario a borrar: ");
        String dni = sc.next();
        int p = buscaDni(dni);
        if (p == -1) {
            System.out.println("Ese usuario no existe en la biblioteca");
        } else {
            usuarios.remove(p);
            System.out.println("El usuario ha sido eliminado con exito");
        }
    }

    /**
     *
     * Metodo para mostrar la lista de prestamos
     *
     */
    private static void listaPrestamos() {
        System.out.println("");
        for (Prestamo p : prestamos) {
            System.out.println(p);
        }
    }

    /**
     *
     * Metodo para buscar un libro
     *
     */
    public static int buscaIsbn(String isbn) {
        int pos = -1;
        int i = 0;
        for (Libro l : libros) {
            if (l.getIsbn().equalsIgnoreCase(isbn)) {
                pos = i;
                break;
            }
            i++;
        }
        return pos;
    }

    /**
     *
     * Metodo para buscar un usuario
     *
     */
    public static int buscaDni(String dni) {
        int pos = -1;
        int i = 0;
        for (Usuario u : usuarios) {
            if (u.getDni().equalsIgnoreCase(dni)) {
                pos = i;
                break;
            }
            i++;
        }
        return pos;
    }
    /**
     *
     * Metodo para buscar un prestamo
     *
     */
    public static int buscaPrestamo(String dni, String isbn) {
        int pos = -1;
        for (int i = 0; i < prestamos.size(); i++) {
            if (prestamos.get(i).getUsuarioPrest().getDni().equals(dni)
                    && prestamos.get(i).getLibroPrest().getIsbn().equals(isbn)) {
                pos = i;
                break;
            }
        } 
        return pos;
    }

    /**
     *
     * Metodo para realizar prestamos comprobando si hay ejemplares disponibles
     * buscando mediante el ISBN, y luego realizandolos a nombre del usuario
     * mediante el DNI
     *
     */
    public static void nuevoPrestamo() {
        LocalDate hoy = LocalDate.now();
        System.out.print("Introduce el ISBN del libro para el prestamo: ");
        String libroPrest = sc.next();
        int libroPos = buscaIsbn(libroPrest);
        if (libroPos == -1) {
            System.out.println("Ese libro no existe en la biblioteca");
        } else {
            Libro libro = libros.get(libroPos);
            if (libro.getEjemplares() <= 0) {
                System.out.println("No quedan ejemplares de este libro");
                return;
            }
            System.out.print("Introduce el DNI del usuario para el prestamo: ");
            String usuarioPrest = sc.next();
            int usuarioPos = buscaDni(usuarioPrest);
            if (usuarioPos == -1) {
                System.out.println("Este usuario no existe en la biblioteca");
            } else {
                prestamos.add(new Prestamo(libros.get(libroPos), usuarios.get(usuarioPos), hoy, hoy.plusDays(15)));
                System.out.println("Prestamo realizado con exito");
            }
        }
    }

    /**
     *
     * Metodo para realizar prorrogas
     *
     */
    public static void prorrogaPrest() {
        System.out.println("Introduce el DNI del usuario");
        String dni = sc.next();
        System.out.println("Introduce el ISBN del libro prestado");
        String isbn = sc.next();
        int posPrestamo=buscaPrestamo(dni, isbn);
        if (posPrestamo==-1) {
            System.out.println("No hay ningun prestamo con esas caracteristicas");
        } else {
            prestamos.get(posPrestamo).setFechaDev(prestamos.get(posPrestamo).getFechaDev().plusDays(15));
            System.out.println("Prorroga realizada con exito");
        }
    }

    /**
     *
     * Metodo para realizar devoluciones
     *
     */
    public static void devolucion() {
        System.out.println("Introduce el DNI del usuario");
        String dni=sc.next();
        System.out.println("Introduce el ISBN del libro a devolver");
        String isbn=sc.next();
        int posPrestamo=buscaPrestamo(dni, isbn);
        if (posPrestamo==-1) {
            System.out.println("El prestamo no existe");
        } else {
            prestamos.get(posPrestamo).setFechaDev(LocalDate.now());
            libros.get(buscaIsbn(isbn))
                    .setEjemplares(libros.get(buscaIsbn(isbn)).getEjemplares()+1);
            prestamosHist.add(prestamos.get(posPrestamo));
            prestamos.remove(posPrestamo);
            System.out.println("Devolucion realizada con exito");
        }
        
    }
}