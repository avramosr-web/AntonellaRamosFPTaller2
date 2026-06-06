import java.util.Scanner;

public class AntonellaRamosFPTaller2 {
    public static void main(String[] args) {

        Scanner info = new Scanner(System.in);

        int hour;
        int seats;
        String name;
        String id;
        int age;
        int ticket;
        int bags;
        double weight;

        System.out.println("Ingrese la hora actual (formato 24 horas): ");
        hour = info.nextInt();

        if (hour >= 8 && hour <= 20) {

            System.out.println("Ingrese cantidad de asientos reservados: ");
            seats = info.nextInt();

            if (seats > 0) {

                info.nextLine(); // Limpiar buffer

                System.out.println("Ingrese nombre: ");
                name = info.nextLine();

                System.out.println("Ingrese cédula o pasaporte: ");
                id = info.nextLine();

                System.out.println("Ingrese edad: ");
                age = info.nextInt();

                System.out.println("Seleccione tipo de boleto:");
                System.out.println("1. Nacional");
                System.out.println("2. Internacional");
                ticket = info.nextInt();

                if (ticket == 1) {
                    System.out.println("Ruta: Quito - Guayaquil");
                } else {
                    System.out.println("Ruta: Quito - Madrid");
                }

                System.out.println("Ingrese cantidad de maletas: ");
                bags = info.nextInt();

                System.out.println("Ingrese peso total del equipaje: ");
                weight = info.nextDouble();

                if (bags <= 2 && weight <= 23) {
                    System.out.println("Reserva confirmada");
                } else {
                    System.out.println("Equipaje excedido");
                }

            } else {
                System.out.println("No hay asientos d10isponibles");
            }

        } else {
            System.out.println("Horario de reservas cerrado");
        }

        info.close();
    }
}