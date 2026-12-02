package edu.jp.EquipmentRental.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.jp.EquipmentRental.Entity.Rental;
import edu.jp.EquipmentRental.service.RentalService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/Rental")
public class RentalController {

	@Autowired
	private RentalService ser;
	
	// Book rental
	@PostMapping("/Book") 
	public Rental bookRental(@Valid @RequestBody Rental rental) {
		return ser.bookRental(rental); 
		}
	// Get all rentals 
	@GetMapping("/GetAll")
	public List<Rental> getAllRentals() {
		return ser.getAllRentals(); 
		}
	
	// Get rental by ID
	@GetMapping("/FindByid/{id}")
	public Rental getRentalById(@PathVariable long id) {
		return ser.getRentalById(id);
		}
	// Delete rental 
	@DeleteMapping("/DeleteById/{id}")
	public String deleteRental(@PathVariable long id) {
		return ser.deleteRental(id);
		}
	
	// Return equipment 
	@PutMapping("/ReturnByID/{rentalId}") 
	public Rental returnEquipment( @PathVariable long rentalId) { 
		return ser.returnEquipment(rentalId); 
		}
}
