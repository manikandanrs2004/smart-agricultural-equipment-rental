package edu.jp.EquipmentRental.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import edu.jp.EquipmentRental.Entity.Customer;
import edu.jp.EquipmentRental.Repository.CustomerRepositary;

@Service
public class CustomerService {

	@Autowired
	CustomerRepositary repo;

	public Customer addone(Customer c) {
		return repo.save(c);
	}

	public List<Customer> addAll(List<Customer> c) {
		return repo.saveAll(c);
	}

	public Customer findbyid(long id) {
		return repo.findById(id).orElseThrow(()->
							new RuntimeException("Customer not found with id:"+id));
	}

	public List<Customer> getall() {
		return repo.findAll();
	}

	public Customer update(long id, Customer newcustomer) {
		Customer oldcustomer=repo.findById(id).orElse(null);
		
		if(oldcustomer != null) {
			oldcustomer.setName(newcustomer.getName());
			oldcustomer.setEmail(newcustomer.getEmail());
			oldcustomer.setPhoneNumber(newcustomer.getPhoneNumber());
			oldcustomer.setAddress(newcustomer.getAddress());
			oldcustomer.setCity(newcustomer.getCity());
			
			return repo.save(oldcustomer);
		}
		return null;
	}

	public String deletebyid(long id) {
		Customer cust=repo.findById(id).orElse(null);
		
		if(cust != null) {
			repo.deleteById(id);
			return "User Deleted Successfully";
		}
		return "Not found";
	}

	public List<Customer> findbyname(String name) {
		return repo.findByName(name);
	}

	public List<Customer> findbycity(String city) {
		return repo.findByCity(city);
	}

	public Page<Customer> getCustomers( int page, int size, String field, String direction) {

	    Sort sort;

	    if (direction.equalsIgnoreCase("desc")) {
	        sort = Sort.by(field).descending();
	    } else {
	        sort = Sort.by(field).ascending();
	    }

	    Pageable pageable = PageRequest.of(page, size, sort);

	    return repo.findAll(pageable);
	}
}
