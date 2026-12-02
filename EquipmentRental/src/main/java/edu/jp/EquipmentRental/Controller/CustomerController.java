package edu.jp.EquipmentRental.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.jp.EquipmentRental.Entity.Customer;
import edu.jp.EquipmentRental.service.CustomerService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/Customer")
public class CustomerController {

	@Autowired
	CustomerService ser;
	
	@PostMapping("/AddOne")
	public Customer addone(@Valid @RequestBody Customer c) {
		return ser.addone(c);
	}
	@PostMapping("/AddAll")
	public List<Customer> addAll(@RequestBody List<Customer> c){
		return ser.addAll(c);
	}
	@GetMapping("/FindById{id}")
	public Customer findbyid(@PathVariable long id) {
		return ser.findbyid(id);
	}
	@GetMapping("/GetAll")
	public List<Customer> getall(){
		return ser.getall();
	}
	@PutMapping("/Update{id}")
	public Customer update(@PathVariable long id,@RequestBody Customer newcustomer) {
		return ser.update(id,newcustomer);
	}
	@DeleteMapping("/DeleteById")
	public String deletebyid(@PathVariable long id) {
		return ser.deletebyid(id);
	}
	@GetMapping("/FindByName{name}")
	public List<Customer> findbyname(@PathVariable String name){
		return ser.findbyname(name);
	}
	@GetMapping("/FindByCity{city}")
	public List<Customer> findbycity(@PathVariable String city){
		return ser.findbycity(city);
	}
	@GetMapping("/pagination")
	public Page<Customer> getCustomers( @RequestParam int page,@RequestParam int size, 
							@RequestParam String field, @RequestParam String direction) {

	    return ser.getCustomers(page, size, field, direction);
	}
	
}
