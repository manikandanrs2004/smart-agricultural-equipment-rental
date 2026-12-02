package edu.jp.EquipmentRental.service;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import edu.jp.EquipmentRental.Entity.Customer;
import edu.jp.EquipmentRental.Entity.Equipment;
import edu.jp.EquipmentRental.Entity.Rental;
import edu.jp.EquipmentRental.Entity.RentalStatus;
import edu.jp.EquipmentRental.Repository.CustomerRepositary;
import edu.jp.EquipmentRental.Repository.EquipmentRepoitory;
import edu.jp.EquipmentRental.Repository.RentalRepositary;

@Service
public class RentalService {
	@Autowired 
	private RentalRepositary rentalRepo; 
	@Autowired 
	private CustomerRepositary customerRepo; 
	@Autowired 
	private EquipmentRepoitory equipmentRepo;
	
	// 1. Book a rental
	 public Rental bookRental(Rental rental) { // Check customer 
	long customerId = rental.getCustomer().getCustomerId(); Customer customer = customerRepo.findById(customerId) .orElseThrow(() -> new RuntimeException("Customer not found")); 
	// Check equipment
	 long equipmentId = rental.getEquipment().getId(); Equipment equipment = equipmentRepo.findById(equipmentId) .orElseThrow(() -> new RuntimeException("Equipment not found"));
	 
	// Check availability
	 if (!equipment.isAvailable()) { throw new RuntimeException("Equipment is not available"); }
	 // Calculate rental days
	 long days = ChronoUnit.DAYS.between(
		        rental.getRentalDate(),
		        rental.getReturnDate()
		);

		if (days < 1) {
		    throw new RuntimeException(
		        "Return date must be after rental date"
		    );
		}
	// Calculate amount 
	BigDecimal rentPerDay = BigDecimal.valueOf(equipment.getRentperday());
	 BigDecimal totalAmount = rentPerDay.multiply(BigDecimal.valueOf(days)); 
	// Set values
	 rental.setCustomer(customer);
	 rental.setEquipment(equipment);
	 rental.setTotalDays((int) days);
	 rental.setTotalAmount(totalAmount);
	 rental.setStatus(RentalStatus.BOOKED); 
	// Make equipment unavailable
	 equipment.setAvailable(false);
	 equipmentRepo.save(equipment);
	 // Save rental
	 return rentalRepo.save(rental);
	 }
	 
	// 2. Get all rentals
	 public java.util.List<Rental> getAllRentals() {
	 return rentalRepo.findAll();
	 }
	 
	// 3. Get rental by ID 
	 public Rental getRentalById(long id) {
	  return rentalRepo.findById(id) .orElseThrow(() -> new RuntimeException("Rental not found")); 
	 }
	 
	// 4. Delete rental
	 public String deleteRental(long id) {
	 Rental rental = rentalRepo.findById(id) .orElseThrow(() ->
	 new RuntimeException("Rental not found")); rentalRepo.delete(rental);
	 return "Rental deleted successfully";
	 }
	 
	// 5. Return equipment
	 public Rental returnEquipment(long rentalId) { 
	Rental rental = rentalRepo.findById(rentalId) 
	.orElseThrow(() ->
	 new RuntimeException("Rental not found")); 
	
	if (rental.getStatus() == RentalStatus.RETURNED) {
	    throw new RuntimeException(
	        "Equipment has already been returned"
	    );
	}
	
	// Change rental status
	 rental.setStatus(RentalStatus.RETURNED);
	 
	 // Make equipment available again
	 Equipment equipment = rental.getEquipment();
	 equipment.setAvailable(true);
	 equipmentRepo.save(equipment);
	 return rentalRepo.save(rental);
	 }
 }

