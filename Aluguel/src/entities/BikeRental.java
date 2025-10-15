package entities;

import java.time.LocalDateTime;

public class BikeRental {
	
	private String clientName;
	private String bikeModel;
	private LocalDateTime finish;
	private LocalDateTime start;
	private Invoice invoice;
	
	
	public BikeRental(String clientName, String bikeModel, LocalDateTime finish, LocalDateTime start) {
		this.clientName = clientName;
		this.bikeModel = bikeModel;
		this.finish = finish;
		this.start = start;
	}


	public String getClientName() {
		return clientName;
	}


	public String getBikeModel() {
		return bikeModel;
	}


	public LocalDateTime getFinish() {
		return finish;
	}


	public LocalDateTime getStart() {
		return start;
	}


	public Invoice getInvoice() {
		return invoice;
	}


	public void setInvoice(Invoice invoice) {
		this.invoice = invoice;
	}
	
	
	
	
	
	

}
