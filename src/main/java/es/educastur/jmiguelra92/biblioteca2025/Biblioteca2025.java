package es.educastur.jmiguelra92.biblioteca2025;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Biblioteca2025 {

    private static ArrayList<Libro> libros = new ArrayList();
    private static ArrayList<Usuario> usuarios = new ArrayList();
    private static ArrayList<Prestamo> prestamos = new ArrayList();
    private static ArrayList<Prestamo> prestamosHist = new ArrayList();
    private static ArrayList<Libro> prestamosAct = new ArrayList();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        //cargaDatos();
        cargaDatosPrueba12();
        menuPrincipal();
        //prestamosUsuario();
        //totalPrestamos();

        //uno();
        //dos();
        //tres();
        //cuatro();
        //cinco();
    }

    /**
     *
     * Metodo para pre-cargar datos al programa
     *
     *
     */
    /*
      public static void cargaDatos() { libros.add(new Libro("1-11", "El
      Hobbit", "JRR Tolkien", "Aventuras", 3)); libros.add(new Libro("1-22",
      "El Silmarillon", "JRR Tolkien", "Aventuras", 3)); libros.add(new
      Libro("1-33", "El Medico", "N. Gordon", "Aventuras", 4)); libros.add(new
      Libro("1-44", "Chaman", "N. Gordon", "Aventuras", 3)); libros.add(new
      Libro("1-55", "Momo", "M. Ende", "Aventuras", 2)); libros.add(new
      Libro("1-66", "Paraiso inhabitado", "A.M.Matute", "Aventuras", 2));
      libros.add(new Libro("1-77", "Olvidado Rey Gudu", "A.M.Matute",
      "Aventuras", 0)); libros.add(new Libro("1-88", "El ultimo barco",
      "D.Villar", "Novela Negra", 3)); libros.add(new Libro("1-99", "Ojos de
      agua", "D.Villar", "Novela Negra", 0));
     
      usuarios.add(new Usuario("11", "Ana", "ana@email.com", "621111111"));
      usuarios.add(new Usuario("22", "David", "david@email.com", "622222222"));
      usuarios.add(new Usuario("33", "Bea", "bea@email.com", "623333333"));
      usuarios.add(new Usuario("44", "Lucas", "lucas@email.com", "624444444"));
      usuarios.add(new Usuario("55", "Carlota", "carlota@email.com",
      "625555555")); usuarios.add(new Usuario("66", "Juan", "juan@email.com",
      "626666666"));
     
      LocalDate hoy = LocalDate.now(); //OBTENEMOS LA FECHA DE HOY CON EL
      MÉTODO now()
     
      //PRESTAMOS "NORMALES" REALIZADOS HOY Y QUE SE HAN DE DEVOLVER EN 15
      DÍAS prestamos.add(new Prestamo(libros.get(0), usuarios.get(0), hoy,
      hoy.plusDays(15))); prestamos.add(new Prestamo(libros.get(1),
      usuarios.get(0), hoy, hoy.plusDays(15))); prestamos.add(new
      Prestamo(libros.get(5), usuarios.get(0), hoy, hoy.plusDays(15)));
      prestamos.add(new Prestamo(libros.get(6), usuarios.get(4), hoy,
      hoy.plusDays(15))); prestamos.add(new Prestamo(libros.get(6),
      usuarios.get(1), hoy, hoy.plusDays(15))); //PRESTAMOS QUE YA TENIAN QUE
      HABER SIDO DEVUELTOS PORQUE SU FECHA DE DEVOLUCIÓN ES ANTERIOR A HOY
      prestamos.add(new Prestamo(libros.get(5), usuarios.get(1),
      hoy.minusDays(17), hoy.minusDays(2))); prestamos.add(new
      Prestamo(libros.get(1), usuarios.get(4), hoy.minusDays(18),
      hoy.minusDays(3))); prestamos.add(new Prestamo(libros.get(2),
      usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5))); prestamos.add(new
      Prestamo(libros.get(3), usuarios.get(4), hoy.minusDays(20),
      hoy.minusDays(5)));
     
      //PRESTAMOS HISTORICOS QUE YA HAN SIDO DEVUELTOS Y POR TANTO ESTÁN EN LA
      COLECCION prestamosHist prestamosHist.add(new Prestamo(libros.get(0),
      usuarios.get(0), hoy.minusDays(20), hoy.minusDays(5)));
      prestamosHist.add(new Prestamo(libros.get(2), usuarios.get(0),
      hoy.minusDays(20), hoy.minusDays(5))); prestamosHist.add(new
      Prestamo(libros.get(7), usuarios.get(4), hoy.minusDays(20),
      hoy.minusDays(5))); prestamosHist.add(new Prestamo(libros.get(5),
      usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
      prestamosHist.add(new Prestamo(libros.get(1), usuarios.get(1),
      hoy.minusDays(20), hoy.minusDays(5))); prestamosHist.add(new
      Prestamo(libros.get(7), usuarios.get(2), hoy.minusDays(15), hoy));
      prestamosHist.add(new Prestamo(libros.get(6), usuarios.get(3),
      hoy.minusDays(15), hoy)); }
     */
    public static void cargaDatosPrueba12() {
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

        LocalDate hoy = LocalDate.now(); //OBTENEMOS LA FECHA DE HOY CON EL MÉTODO now()

        //PRESTAMOS "NORMALES" REALIZADOS HOY Y QUE SE HAN DE DEVOLVER EN 15 DÍAS
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(1), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(0), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(4), hoy, hoy.plusDays(15)));
        prestamos.add(new Prestamo(libros.get(0), usuarios.get(1), hoy, hoy.plusDays(15)));
        //PRESTAMOS QUE YA TENIAN QUE HABER SIDO DEVUELTOS PORQUE SU FECHA DE DEVOLUCIÓN ES ANTERIOR A HOY
        prestamos.add(new Prestamo(libros.get(5), usuarios.get(1), hoy.minusDays(17), hoy.minusDays(2)));
        prestamos.add(new Prestamo(libros.get(1), usuarios.get(4), hoy.minusDays(18), hoy.minusDays(3)));
        prestamos.add(new Prestamo(libros.get(2), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));
        prestamos.add(new Prestamo(libros.get(3), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(5)));

        //PRESTAMOS HISTORICOS QUE YA HAN SIDO DEVUELTOS Y POR TANTO ESTÁN EN LA COLECCION prestamosHist
        prestamosHist.add(new Prestamo(libros.get(0), usuarios.get(0), hoy.minusDays(30), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(2), usuarios.get(0), hoy.minusDays(30), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(7), usuarios.get(4), hoy.minusDays(30), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(5), usuarios.get(4), hoy.minusDays(20), hoy.minusDays(15)));
        prestamosHist.add(new Prestamo(libros.get(1), usuarios.get(1), hoy.minusDays(20), hoy.minusDays(5)));
        prestamosHist.add(new Prestamo(libros.get(7), usuarios.get(2), hoy.minusDays(10), hoy));
        prestamosHist.add(new Prestamo(libros.get(6), usuarios.get(3), hoy.minusDays(10), hoy));
    }

    /**
     *
     * Metodo para buscar un libro
     *
     * @param isbn
     * @return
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
     * @param dni
     * @return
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
     * @param dni
     * @param isbn
     * @return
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

    /**
     *
     * Menu de libros
     *
     */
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
            System.out.println("\t\t\t 1.Fuera de plazo");
            System.out.println("\t\t\t 2.Lista de Usuarios");
            System.out.println("\t\t\t 3.Lista de prestamos");
            System.out.println("\t\t\t 9.Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    listaPrestamos();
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
     * Metodo para realizar prestamos comprobando si hay ejemplares disponibles
     * buscando mediante el ISBN, y luego realizandolos a nombre del usuario
     * mediante el DNI
     *
     */
    /*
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
     */
    private static void nuevoPrestamo() {
        System.out.println("Identificacion del usuario:");
        String dni = sc.next();

        int posUsuario = buscaDni(dni);
        if (posUsuario == -1) {
            System.out.println("No es usuario de la biblioteca");
        } else {
            System.out.println("Identificacion del libro:");
            String isbn = sc.next();

            try {
                int posLibro = stockLibro(isbn); // LLAMO AL METODO stockLibro, PUEDEN SALTAR 2 EXCEPCIONES
                LocalDate hoy = LocalDate.now();
                prestamos.add(new Prestamo(libros.get(posLibro), usuarios.get(posUsuario), hoy, hoy.plusDays(15)));
                libros.get(posLibro).setEjemplares(libros.get(posLibro).getEjemplares() - 1);
            } catch (LibroNoExiste ex) {
                System.out.println(ex.getMessage());
            } catch (LibroNoDisponible ex) {
                System.out.println(ex.getMessage());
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
        int posPrestamo = buscaPrestamo(dni, isbn);
        if (posPrestamo == -1) {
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
        String dni = sc.next();
        System.out.println("Introduce el ISBN del libro a devolver");
        String isbn = sc.next();
        int posPrestamo = buscaPrestamo(dni, isbn);
        if (posPrestamo == -1) {
            System.out.println("El prestamo no existe");
        } else {
            prestamos.get(posPrestamo).setFechaDev(LocalDate.now());
            libros.get(buscaIsbn(isbn))
                    .setEjemplares(libros.get(buscaIsbn(isbn)).getEjemplares() + 1);
            prestamosHist.add(prestamos.get(posPrestamo));
            prestamos.remove(posPrestamo);
            System.out.println("Devolucion realizada con exito");
        }

    }

    /**
     *
     * Metodo para mostrar la lista de prestamos activos y fuera de plazo
     *
     */
    public static void listaPrestamos() {
        LocalDate hoy = LocalDate.now();
        System.out.println("");
        for (Prestamo p : prestamos) {
            if (p.getFechaDev().isBefore(hoy)) {
                System.out.println("Estos son los libros fuera de plazo de devolucion");
                System.out.println(p);

            }
        }
        System.out.println("");
        for (Prestamo p : prestamos) {
            if (!p.getFechaDev().isBefore(hoy)) {
                System.out.println("Prestamos activos en plazo de devolucion");
                System.out.println(p);
            }
        }
        System.out.println("");
    }

    /**
     *
     * Metodo para mostrar el historico de prestamos
     *
     */
    private static void listaPrestamosHist() {
        System.out.println("");
        for (Prestamo p : prestamosHist) {
            System.out.println(p);
        }
    }

    /**
     *
     * Metodo para mostrar los prestamos activos e historicos de un usuario
     * pidiendo su dni
     *
     */
    public static void prestamosUsuario() {
        System.out.print("Introduce el DNI del usuario ");
        String dni = sc.next();
        int pos = buscaDni(dni);
        if (pos == -1) {
            System.out.println("Este usuario no existe en la biblioteca");
        } else {
            System.out.println("Prestamos activos del usuario " + usuarios.get(pos).getNombre());
            for (Prestamo p : prestamos) {
                //Alternativa if (p.getUsuarioPrest().equals(usuarios.get(pos)){
                if (p.getUsuarioPrest().getDni().equalsIgnoreCase(dni)) {
                    System.out.println(p);
                }
            }
            System.out.println("Prestamos historicos de " + usuarios.get(pos).getNombre());
            for (Prestamo p : prestamosHist) {
                if (p.getUsuarioPrest().getDni().equalsIgnoreCase(dni)) {
                    System.out.println(p);
                }
            }
        }
    }

    /**
     *
     * Metodo para mostrar el total de prestamos activos y el total de prestamos
     * general del usuario pidiendo el dni
     *
     */
    public static void totalPrestamos() {
        System.out.print("Introduce el DNI del usuario ");
        String dni = sc.next();
        int contador = 0;
        int contadorHist = 0;
        int pos = buscaDni(dni);
        if (pos == -1) {
            System.out.println("Este usuario no existe en la biblioteca");
        } else {
            for (Prestamo p : prestamos) {
                if (p.getUsuarioPrest().getDni().equalsIgnoreCase(dni)) {
                    contador++;
                }
            }
            for (Prestamo p : prestamosHist) {
                if (p.getUsuarioPrest().getDni().equalsIgnoreCase(dni)) {
                    contadorHist++;
                }
            }
            System.out.println("El usuario tiene " + contador + " prestamos activos");
            System.out.println("Ha realizado " + (contador + contadorHist) + " prestamos en total");
        }
    }

    /**
     *
     * Metodo para consultar el listado contabilizado de prestamos de un libro
     *
     *
     */
    public static void uno() {
        System.out.print("Introduce el ISBN del libro a consultar ");
        String isbn = sc.next();
        System.out.println("Prestamos activos para el libro: " + libros.get(buscaIsbn(isbn)).getTitulo());
        int contador = 0;
        int pos = buscaIsbn(isbn);
        if (pos == -1) {
            System.out.println("Este libro no existe en la biblioteca");
        } else {
            for (Prestamo p : prestamos) {
                if (p.getLibroPrest().getIsbn().equalsIgnoreCase(isbn)) {
                    System.out.println(libros.get(buscaIsbn(isbn)).getTitulo() + " - " + p.getUsuarioPrest().getNombre() + " - " + p.getFechaPrest() + " | " + p.getFechaDev());
                    contador++;
                }
            }
            System.out.println(libros.get(buscaIsbn(isbn)).getTitulo() + " tiene " + contador + " prestamos actualmente");

        }

    }

    /**
     *
     * Metodo para consultar los libros que nunca han sido prestados
     *
     */
    public static void dos() {
        System.out.println("Libros que nunca han sido prestados: ");
        for (Libro l : libros) {
            boolean prestado = false;
            for (Prestamo p : prestamos) {
                if (p.getLibroPrest().equals(l)) {
                    prestado = true;
                    break;
                }
            }
            if (!prestado) {
                for (Prestamo p : prestamosHist) {
                    if (p.getLibroPrest().equals(1)) {
                        prestado = true;
                        break;
                    }
                }
            }
            if (!prestado) {
                System.out.println(l);
            }
        }
    }

    /**
     *
     * Metodo para consultar los usuarios que tienen al menos un prestamo activo
     *
     */
    public static void tres() {
        /*
        LocalDate hoy = LocalDate.now();
        System.out.println("");
        System.out.println("Prestamos activos en plazo de devolucion");
        for (Prestamo p : prestamos) {
            if (!p.getFechaDev().isBefore(hoy)) {
                System.out.println(p);
            }
        }
         */
        System.out.println("Prestamos activos en plazo de devolucion");
        for (Usuario u : usuarios) {
            int cont = 0;
            for (Prestamo p : prestamos) {

                if (p.getUsuarioPrest() == u) {
                    cont++;
                    break;
                }
            }
            if (cont > 0) {
                System.out.println(u.getNombre());
            }
        }
    }

    /**
     *
     * Metodo para consultar los prestamos activos fuera de plazo de devolucion
     *
     */
    public static void cuatro() {
        LocalDate hoy = LocalDate.now();
        /*
        System.out.println("");
        for (Prestamo p : prestamos) {
            if (p.getFechaDev().isBefore(hoy)) {
                System.out.println("Estos son los libros fuera de plazo de devolucion");
                System.out.println(p);

            }
        }
         */
        System.out.println("Estos son los libros fuera de plazo de devolucion");
        for (Usuario u : usuarios) {
            boolean tieneFueraPlazo = false;
            for (Prestamo p : prestamos) {
                if (p.getUsuarioPrest().equals(u) && p.getFechaDev().isBefore(LocalDate.now())) {
                    tieneFueraPlazo = true;
                    break;
                }
            }
            if (tieneFueraPlazo == true) {
                System.out.println(u);
            }
        }
    }

    /**
     *
     * Metodo para consultar los prestamos realizados en noviembre
     *
     */
    public static void cinco() {
        System.out.println("Prestamos realizados en noviembre");
        for (Prestamo p : prestamos) {
            if (p.getFechaPrest().getMonthValue() == 11) {
                System.out.println(p.getLibroPrest().getTitulo() + " - " + p.getUsuarioPrest().getNombre() + " - " + p.getFechaPrest() + " | " + p.getFechaDev());
            }
        }
        for (Prestamo p : prestamosHist) {
            if (p.getFechaPrest().getMonthValue() == 11) {
                System.out.println(p.getLibroPrest().getTitulo() + " - " + p.getUsuarioPrest().getNombre() + " - " + p.getFechaPrest() + " | " + p.getFechaDev());
            }
        }
    }

    /**
     *
     * Metodo para añadir excepciones si no hay stock o no existe dicho libro
     *
     */
    public static int stockLibro(String isbn) throws LibroNoExiste, LibroNoDisponible {
        int pos = buscaIsbn(isbn);
        if (pos == -1) {
            throw new LibroNoExiste("No existe en esta biblioteca la referencia: " + isbn);
        } else if (libros.get(pos).getEjemplares() == 0) {
            String cadena = "No hay unidades del libro " + libros.get(pos).getTitulo()
                    + " disponibles actualmente"
                    + "\nFechas de devolución previstas: ";
            for (Prestamo p : prestamos) {
                if (p.getLibroPrest().getIsbn().equals(isbn)) {
                    cadena = cadena + "\n * " + p.getFechaDev();
                }
            }
            throw new LibroNoDisponible(cadena);
        }
        return pos;
    }

    public static boolean esInt(String s) {
        int n;
        try {
            n = Integer.parseInt(s);
            return true;

        } catch (NumberFormatException ex) {
            return false;
        }
    }

    public static boolean esDouble(String s) {
        Double n;
        try {
            n = Double.parseDouble(s);
            return true;

        } catch (NumberFormatException ex) {
            return false;
        }
    }

    public static boolean validarDNI(String dni) {
        //Verificar si tiene un formato valido
        if (dni.isBlank() || !dni.matches("\\d{8} [A-HJ-NP-TV-Z]")) {
            return false;
        }
        //Extraer el numero y la letra del DNI
        String numeroStr = dni.substring(0, 8);
        char letra = dni.charAt(8);

        //Calcular la letra correspondiente al numero del DNI
        char letraCalculada = calcularLetraDNI(Integer.parseInt(numeroStr));

        //Devuelve true si la letra del DNI y la calculada es corercta. se devuelve true si se cumple, y false si no.
        return letra == letraCalculada;
    }

    private static char calcularLetraDNI(int numero) {
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        return letras.charAt(numero % 23);
    }

    public static void listadosConStreams() {
        //Listados generales de libros y usuarios con STREAMS
        System.out.println("Libros listados desde un STREAM:");
        libros.stream().forEach(l -> System.out.println(l));
        System.out.println("\nUsuarios listados desde un STREAM:");
        usuarios.stream().forEach(u -> System.out.println(u));

        //Listados selectivos (filter) con STREAMS
        System.out.println("\nLibros de la seccion aventuras:");
        libros.stream().filter(l -> l.getGenero().equalsIgnoreCase("aventuras"))
                .forEach(l -> System.out.println(l));

        System.out.println("\nLibros de la seccion novela negra o del autor JRR tolkien:");
        libros.stream().filter(l -> l.getGenero().equalsIgnoreCase("novela negra")
                || l.getAutor().equalsIgnoreCase("jrr tolkien"))
                .forEach(l -> System.out.println(l));

        System.out.println("\nPrestamos fuera de plazo:");
        prestamos.stream().filter(p -> p.getFechaDev().isBefore(LocalDate.now()))
                .forEach(p -> System.out.println(p));

        System.out.println("\nPrestamos activos y no activos del usuario(teclear NOMBRE):");
        String nombre = sc.next();
        prestamos.stream().filter(p -> p.getUsuarioPrest().getNombre().equalsIgnoreCase(nombre))
                .forEach(p -> System.out.println(p));
        prestamosHist.stream().filter(p -> p.getUsuarioPrest().getNombre().equalsIgnoreCase(nombre))
                .forEach(p -> System.out.println(p));

        System.out.println("\nPrestamos Fuera de plazo de un usuario(teclear NOMBRE):");
        String nombre2 = sc.next();
        prestamos.stream().filter(p -> p.getUsuarioPrest().getNombre().equalsIgnoreCase(nombre2)
                && p.getFechaDev().isBefore(LocalDate.now()))
                .forEach(p -> System.out.println(p));

        System.out.println("\nPrestamos activos de libros del genero aventuras:");
        prestamos.stream().filter(p -> p.getLibroPrest().getGenero().equalsIgnoreCase("aventuras"))
                .forEach(p -> System.out.println(p));

    }
    
        private static void libroMasLeido() {
        ArrayList<Integer> contadoresLibros = new ArrayList();
        int contador;
        for (Libro l : libros) {
            contador = 0;
            for (Prestamo p : prestamos) {
                if (l == p.getLibroPrest()) {
                    contador++;
                }
            }
            contadoresLibros.add(contador);
        }

        int max = 0;
        for (int c : contadoresLibros) {
            if (c > max) {
                max = c;
            }
        }

        System.out.println("El libro/s mas leido/s con " + max + " prestamos es/son: ");

        for (int i = 0; i < contadoresLibros.size(); i++) {
            if (contadoresLibros.get(i) == max) {
                System.out.println(libros.get(i));
            }
        }

        System.out.println("");

        /* CON STREAMS 
        Si existe prestamosHist hay que fusionar ambas colecciones prestamos y prestamosHist
        ArrayList <Prestamo> prestamosTodos= new ArrayList(prestamos);
        prestamosTodos.addAll(prestamosHist);
         */
        Map<Libro, Long> librosLecturas = prestamos.stream()
                .map(p -> p.getLibroPrest())
                .collect(Collectors.groupingBy(p -> p, Collectors.counting()));

        Long maxLecturas = Collections.max(librosLecturas.values());
        System.out.println("El máximo de veces que un libro ha sido préstado es: " + maxLecturas);
        // Para encontrar los libros asociados al valor máximo
        for (Map.Entry<Libro, Long> entry : librosLecturas.entrySet()) {
            if (entry.getValue().equals(maxLecturas)) {
                System.out.println(entry.getKey());
            }
        }
    }

    private static void usuarioMasLector() {
        ArrayList<Integer> contadoresUsuarios = new ArrayList();
        int contador;
        for (Usuario u : usuarios) {
            contador = 0;
            for (Prestamo p : prestamos) {
                if (u == p.getUsuarioPrest()) {
                    contador++;
                }
            }

            contadoresUsuarios.add(contador);
        }

        int max = 0;
        for (int c : contadoresUsuarios) {
            if (c > max) {
                max = c;
            }
        }

        System.out.println("Los usuarios/as mas lectores/as con " + max + " prestamos son: ");

        for (int i = 0; i < contadoresUsuarios.size(); i++) {
            if (contadoresUsuarios.get(i) == max) {
                System.out.println(usuarios.get(i));
            }
        }

        /* CON STREAMS 
        Si existe prestamosHist hay que fusionar ambas colecciones prestamos y prestamosHist
        ArrayList <Prestamo> prestamosTodos= new ArrayList(prestamos);
        prestamosTodos.addAll(prestamosHist);
         */
        Map<Usuario, Long> usuariosLecturas = prestamos.stream()
                .map(p -> p.getUsuarioPrest())
                .collect(Collectors.groupingBy(p -> p, Collectors.counting()));

        Long maxLecturas = Collections.max(usuariosLecturas.values());
        System.out.println("El máximo préstamos que ha realizado un usuario ha sido: " + maxLecturas);
        // Para encontrar los usuarios asociados al valor máximo
        for (Map.Entry<Usuario, Long> entry : usuariosLecturas.entrySet()) {
            if (entry.getValue().equals(maxLecturas)) {
                System.out.println(entry.getKey());
            }
        }

    }

    public static void ordenarConStreams(){
        System.out.println("\nListado de libros ordenados alfabeticamente por título:");
        libros.stream().sorted(Comparator.comparing(Libro::getTitulo)).forEach(l->System.out.println(l));
     
        System.out.println("\nListado de libros ordenados por ejemplares de + a -:");
        libros.stream().sorted(Comparator.comparing(Libro::getEjemplares).reversed()).forEach(l->System.out.println(l));
    
        
        System.out.println("\nListado de Prestamos ordenados por Fecha prestamo:");
        prestamos.stream().sorted(Comparator.comparing(Prestamo::getFechaPrest)).forEach(p->System.out.println(p));
        /*
        System.out.println("\nListado de libros ordenados por número de prestamos:");
        libros.stream().sorted(Comparator.comparing(l->numPrestamosLibro((Libro) l)).reversed())
                .forEach(l->System.out.println(l + " Unidades prestadas: " + numPrestamosLibro(l)));
*/
    }

    public static int numPrestamosLibro(String isbn) {
        int cont = 0;
        for (Prestamo p : prestamos) {
            if (p.getLibroPrest().getIsbn().equalsIgnoreCase(isbn)) {
                cont++;
            }
        }
        for (Prestamo p : prestamosHist) {
            if (p.getLibroPrest().getIsbn().equalsIgnoreCase(isbn)) {
                cont++;

            }
        }
        return cont;
    }
}
