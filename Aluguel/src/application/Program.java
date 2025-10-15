package application;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import entities.BikeRental;
import entities.Invoice;
import services.BrazilTaxService;
import services.RentalService;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.print("Nome do cliente: ");
        String clientName = sc.nextLine();

        System.out.print("Modelo da bicicleta: ");
        String bikeModel = sc.nextLine();

        System.out.print("Retirada (dd/MM/yyyy HH:mm): ");
        LocalDateTime start = LocalDateTime.parse(sc.nextLine(), fmt);

        System.out.print("Devolução (dd/MM/yyyy HH:mm): ");
        LocalDateTime finish = LocalDateTime.parse(sc.nextLine(), fmt);

        System.out.print("Preço por hora: ");
        double pricePerHour = sc.nextDouble();

        System.out.print("Preço por dia: ");
        double pricePerDay = sc.nextDouble();

        BikeRental rental = new BikeRental(clientName, bikeModel, start, finish);

        RentalService rentalService = new RentalService(pricePerHour, pricePerDay, new BrazilTaxService());

        rentalService.processInvoice(rental);

        Invoice invoice = rental.getInvoice();

        System.out.println("\n=== NOTA DE PAGAMENTO ===");
        System.out.printf("Pagamento básico: R$ %.2f%n", invoice.getBasicPayment());
        System.out.printf("Imposto: R$ %.2f%n", invoice.getTax());
        System.out.printf("Pagamento total: R$ %.2f%n", invoice.getTotalPayment());

        sc.close();
		

	}

}
