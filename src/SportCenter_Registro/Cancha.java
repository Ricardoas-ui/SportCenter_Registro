package SportCenter_Registro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cancha {

    static Scanner sc = new Scanner(System.in);

    private Generic<Long, Boolean> estado; 
    private Generic<String, String> info;  
    private double costo;

    private Cliente cliente; 

    static List<Cancha> canchas = new ArrayList<>();

    public Cancha(long id, boolean ocupado, String tipo, String ubicacion, double costo) {
        this.estado = new Generic<>(id, ocupado);
        this.info = new Generic<>(tipo, ubicacion);
        this.costo = costo;
        this.cliente = null;
    }

    // 🔹 REGISTRO
    public static void registro() {
        if (canchas.size() >= 50) {
            System.out.println("Límite alcanzado");
            return;
        }

        System.out.print("ID: ");
        long id = sc.nextLong();
        sc.nextLine();

        for (Cancha c : canchas) {
            if (c.estado.getDato1().equals(id)) {
                System.out.println("ID duplicado");
                return;
            }
        }

        System.out.print("Tipo: ");
        String tipo = sc.nextLine();

        System.out.print("Ubicación: ");
        String ubi = sc.nextLine();

        System.out.print("Costo: ");
        double costo = sc.nextDouble();

        canchas.add(new Cancha(id, false, tipo, ubi, costo));
        System.out.println("Registrado");
    }

   
    public static void listar() {
        if (canchas.isEmpty()) {
            System.out.println("Sin registros");
            return;
        }

        for (Cancha c : canchas) {
            System.out.println(c);
        }
    }

   
    public static void reservar() {
        System.out.print("ID cancha: ");
        long id = sc.nextLong();
        sc.nextLine();

        for (Cancha c : canchas) {
            if (c.estado.getDato1().equals(id)) {

                if (c.estado.getDato2()) {
                    System.out.println("Ya reservada");
                    return;
                }

                System.out.print("Cédula cliente: ");
                String cedula = sc.nextLine();

                System.out.print("Nombre cliente: ");
                String nombre = sc.nextLine();

                c.cliente = new Cliente(cedula, nombre);
                c.estado.setDato2(true);

                System.out.println("Reserva realizada");
                return;
            }
        }

        System.out.println("Cancha no encontrada");
    }

    
    public static void liberar() {
        System.out.print("ID cancha: ");
        long id = sc.nextLong();

        for (Cancha c : canchas) {
            if (c.estado.getDato1().equals(id)) {

                if (!c.estado.getDato2()) {
                    System.out.println("Ya está libre");
                } else {
                    c.estado.setDato2(false);
                    c.cliente = null;
                    System.out.println("Cancha liberada");
                }
                return;
            }
        }

        System.out.println("No encontrada");
    }

   
    public static void disponibilidad() {
        System.out.print("ID cancha: ");
        long id = sc.nextLong();

        for (Cancha c : canchas) {
            if (c.estado.getDato1().equals(id)) {

                if (c.estado.getDato2()) {
                    System.out.println("Ocupada por: " + c.cliente);
                } else {
                    System.out.println("Disponible");
                }
                return;
            }
        }

        System.out.println("No encontrada");
    }

    
    public static void resumen() {
        int ocupadas = 0;

        for (Cancha c : canchas) {
            if (c.estado.getDato2()) {
                ocupadas++;
            }
        }

        System.out.println("Total: " + canchas.size());
        System.out.println("Ocupadas: " + ocupadas);
    }

    @Override
    public String toString() {
        return "ID: " + estado.getDato1() +
                " | Estado: " + (estado.getDato2() ? "Ocupada" : "Disponible") +
                " | Tipo: " + info.getDato1() +
                " | Ubicación: " + info.getDato2() +
                " | Costo: " + costo +
                (cliente != null ? " | " + cliente : "");
    }
}