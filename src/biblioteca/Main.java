/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package biblioteca;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<MaterialBiblioteca> materiales = new ArrayList<>();
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static ArrayList<Transaccion> transacciones = new ArrayList<>();
    private static int contadorTransacciones = 1;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        cargarDatosDePrueba();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            System.out.println();
            switch (opcion) {
                case 1: registrarMaterial(); break;
                case 2: registrarUsuario(); break;
                case 3: prestarMaterial(); break;
                case 4: devolverMaterial(); break;
                case 5: consultarMaterialesDisponibles(); break;
                case 6: verHistorialTransacciones(); break;
                case 7: System.out.println("Hasta luego!"); break;
                default: System.out.println("Opcion no valida.");
            }
            System.out.println();
        } while (opcion != 7);
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("=========================================");
        System.out.println("  SISTEMA DE BIBLIOTECA UNIVERSITARIA");
        System.out.println("=========================================");
        System.out.println("  1. Registrar material");
        System.out.println("  2. Registrar usuario");
        System.out.println("  3. Prestar material");
        System.out.println("  4. Devolver material");
        System.out.println("  5. Consultar materiales disponibles");
        System.out.println("  6. Ver historial de transacciones");
        System.out.println("  7. Salir");
        System.out.println("=========================================");
    }

    private static void registrarMaterial() {
        System.out.println("=== REGISTRAR MATERIAL ===");
        System.out.println("1) Libro   2) Revista   3) Tesis");
        int tipo = leerEntero("Seleccione tipo: ");
        System.out.print("Titulo : "); String titulo = scanner.nextLine();
        System.out.print("Autor  : "); String autor = scanner.nextLine();
        int anio = leerEntero("Year   : ");
        MaterialBiblioteca material = null;
        switch (tipo) {
            case 1:
                System.out.print("ISBN      : "); String isbn = scanner.nextLine();
                System.out.print("Editorial : "); String editorial = scanner.nextLine();
                material = new Libro(titulo, autor, anio, isbn, editorial);
                break;
            case 2:
                int edicion = leerEntero("N. Edicion : ");
                System.out.print("Categoria  : "); String cat = scanner.nextLine();
                material = new Revista(titulo, autor, anio, edicion, cat);
                break;
            case 3:
                System.out.print("Universidad   : "); String uni = scanner.nextLine();
                System.out.print("Grado Academico: "); String grado = scanner.nextLine();
                material = new Tesis(titulo, autor, anio, uni, grado);
                break;
            default:
                System.out.println("Tipo invalido."); return;
        }
        materiales.add(material);
        transacciones.add(new Transaccion(contadorTransacciones++, "SISTEMA", material.getTitulo(), "REGISTRO", "Material registrado"));
        System.out.println("Material registrado correctamente.");
    }

    private static void registrarUsuario() {
        System.out.println("=== REGISTRAR USUARIO ===");
        System.out.print("Nombre : "); String nombre = scanner.nextLine();
        System.out.print("ID     : "); String id = scanner.nextLine();
        System.out.print("Correo : "); String correo = scanner.nextLine();
        usuarios.add(new Usuario(nombre, id, correo));
        transacciones.add(new Transaccion(contadorTransacciones++, id, "-", "REGISTRO", "Usuario registrado"));
        System.out.println("Usuario registrado correctamente.");
    }

    private static void prestarMaterial() {
        System.out.println("=== PRESTAR MATERIAL ===");
        if (materiales.isEmpty() || usuarios.isEmpty()) {
            System.out.println("No hay materiales o usuarios registrados."); return;
        }
        System.out.println("--- Usuarios ---");
        for (int i = 0; i < usuarios.size(); i++)
            System.out.println((i + 1) + ". " + usuarios.get(i).getNombre());
        int uIdx = leerEntero("Seleccione usuario: ") - 1;

        System.out.println("--- Materiales disponibles ---");
        for (int i = 0; i < materiales.size(); i++) {
            MaterialBiblioteca m = materiales.get(i);
            if (m.isDisponible() && m instanceof Prestable)
                System.out.println((i + 1) + ". " + m.getTitulo());
        }
        int mIdx = leerEntero("Seleccione material: ") - 1;

        if (uIdx < 0 || uIdx >= usuarios.size() || mIdx < 0 || mIdx >= materiales.size()) {
            System.out.println("Seleccion invalida."); return;
        }
        Usuario usuario = usuarios.get(uIdx);
        MaterialBiblioteca material = materiales.get(mIdx);
        if (material instanceof Prestable) {
            ((Prestable) material).prestar(usuario);
            transacciones.add(new Transaccion(contadorTransacciones++, usuario.getId(), material.getTitulo(), "PRESTAMO", "Material prestado"));
        } else {
            System.out.println("Este material no se puede prestar, solo consulta en sala.");
        }
    }

    private static void devolverMaterial() {
        System.out.println("=== DEVOLVER MATERIAL ===");
        if (usuarios.isEmpty()) { System.out.println("No hay usuarios registrados."); return; }
        System.out.println("--- Usuarios ---");
        for (int i = 0; i < usuarios.size(); i++)
            System.out.println((i + 1) + ". " + usuarios.get(i).getNombre());
        int uIdx = leerEntero("Seleccione usuario: ") - 1;
        if (uIdx < 0 || uIdx >= usuarios.size()) { System.out.println("Seleccion invalida."); return; }
        Usuario usuario = usuarios.get(uIdx);
        if (usuario.getMaterialesPrestados().isEmpty()) {
            System.out.println("Este usuario no tiene prestamos activos."); return;
        }
        System.out.println("--- Materiales prestados ---");
        ArrayList<MaterialBiblioteca> prestados = usuario.getMaterialesPrestados();
        for (int i = 0; i < prestados.size(); i++)
            System.out.println((i + 1) + ". " + prestados.get(i).getTitulo());
        int mIdx = leerEntero("Seleccione material a devolver: ") - 1;
        if (mIdx < 0 || mIdx >= prestados.size()) { System.out.println("Seleccion invalida."); return; }
        MaterialBiblioteca material = prestados.get(mIdx);
        ((Prestable) material).devolver(usuario);
        transacciones.add(new Transaccion(contadorTransacciones++, usuario.getId(), material.getTitulo(), "DEVOLUCION", "Material devuelto"));
    }

    private static void consultarMaterialesDisponibles() {
        System.out.println("=== MATERIALES DISPONIBLES ===");
        boolean hayDisponibles = false;
        for (MaterialBiblioteca m : materiales) {
            if (m.isDisponible()) { m.mostrarInfo(); System.out.println(); hayDisponibles = true; }
        }
        if (!hayDisponibles) System.out.println("No hay materiales disponibles.");
    }

    private static void verHistorialTransacciones() {
        System.out.println("=== HISTORIAL DE TRANSACCIONES ===");
        if (transacciones.isEmpty()) { System.out.println("Sin transacciones registradas."); return; }
        for (Transaccion t : transacciones) t.mostrarTransaccion();
    }

    private static void cargarDatosDePrueba() {
        materiales.add(new Libro("Clean Code", "Robert Martin", 2008, "978-0132350884", "Prentice Hall"));
        materiales.add(new Revista("National Geographic", "Varios", 2023, 150, "Ciencia"));
        materiales.add(new Tesis("Inteligencia Artificial en la Educacion", "Ana Lopez", 2022, "UNAM", "Maestria"));
        usuarios.add(new Usuario("Carlos Perez", "U001", "carlos@uni.edu"));
        usuarios.add(new Usuario("Maria Garcia", "U002", "maria@uni.edu"));
    }

    private static int leerEntero(String mensaje) {
        int valor = 0;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(scanner.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un numero valido.");
            }
        }
        return valor;
    }
}