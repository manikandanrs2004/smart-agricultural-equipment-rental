package edu.jp.EquipmentRental.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.jp.EquipmentRental.Entity.Equipment;

@Repository
public interface EquipmentRepoitory extends JpaRepository<Equipment, Long>{

	List<Equipment> findByLocation(String location);

	List<Equipment> findByName(String name);

}
