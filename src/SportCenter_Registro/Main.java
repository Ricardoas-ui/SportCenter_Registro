package SportCenter_Registro;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Usuario user = new Usuario();

        String u, p;

        
        do {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Usuario: ");
            u = sc.nextLine();

            System.out.print("Contraseña: ");
            p = sc.nextLine();

            if (!user.validar(u, p)) {
                System.out.println("Datos incorrectos");
            }

        } while (!user.validar(u, p));

        System.out.println("Acceso concedido");

        
        int op;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Registrar cancha");
            System.out.println("2. Listar");
            System.out.println("3. Disponibilidad");
            System.out.println("4. Reservar");
            System.out.println("5. Liberar");
            System.out.println("6. Resumen");
            System.out.println("7. Salir");

            op = sc.nextInt();

            switch (op) {
                case 1: Cancha.registro(); break;
                case 2: Cancha.listar(); break;
                case 3: Cancha.disponibilidad(); break;
                case 4: Cancha.reservar(); break;
                case 5: Cancha.liberar(); break;
                case 6: Cancha.resumen(); break;
                case 7: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida");
            }

        } while (op != 7);
    }
}