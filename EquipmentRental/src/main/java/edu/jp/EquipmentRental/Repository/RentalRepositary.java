package edu.jp.EquipmentRental.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jp.EquipmentRental.Entity.Rental;

public interface RentalRepositary extends JpaRepository<Rental,Long> {

}
