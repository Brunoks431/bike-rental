package services;

import java.time.Duration;

import entities.BikeRental;
import entities.Invoice;

public class RentalService {
	
	private double pricePerHour;
	private double pricePerDay;
	private TaxService taxService;
	
	
	public RentalService(double pricePerHour, double pricePerDay, TaxService taxService) {
		
		this.pricePerHour = pricePerHour;
		this.pricePerDay = pricePerDay;
		this.taxService = taxService;
	}
	
	public void processInvoice(BikeRental bikeRental) {
		double minutes = Duration.between(bikeRental.getStart(),bikeRental.getFinish()).toMinutes();
		double hours = minutes/60;
		
		   double basicPayment;
	        if (hours <= 12.0) {
	            basicPayment = Math.ceil(hours) * pricePerHour;
	        } else {
	            double days = Math.ceil(hours / 24.0);
	            basicPayment = days * pricePerDay;
	        }

	        double tax = taxService.tax(basicPayment);
	        bikeRental.setInvoice(new Invoice(basicPayment, tax));
	    }
	}
	
	
	
	


