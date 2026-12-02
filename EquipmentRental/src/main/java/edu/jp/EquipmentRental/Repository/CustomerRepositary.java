package edu.jp.EquipmentRental.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.jp.EquipmentRental.Entity.Customer;

@Repository
public interface CustomerRepositary extends JpaRepository<Customer, Long>{

	List<Customer> findByName(String name);

	List<Customer> findByCity(String city);

}
