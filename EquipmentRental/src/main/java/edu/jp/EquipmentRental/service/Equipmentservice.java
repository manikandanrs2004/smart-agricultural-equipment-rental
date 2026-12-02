package edu.jp.EquipmentRental.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.jp.EquipmentRental.Entity.Equipment;
import edu.jp.EquipmentRental.Repository.EquipmentRepoitory;

@Service
public class Equipmentservice {
	
	@Autowired
	EquipmentRepoitory repo;

	public Equipment addEquipment(Equipment e) {
		return repo.save(e);
	}

	public List<Equipment> addAllEquipment(List<Equipment> e) {
		return repo.saveAll(e);
	}

	public List<Equipment> findAll() {
		return repo.findAll();
	}

	public Equipment findEquipment(long id) {
		return repo.findById(id).orElse(null);
	}
	
	public Equipment updateEquipment(long id, Equipment newEquipment) {

	    Equipment oldEquipment = repo.findById(id).orElse(null);

	    if (oldEquipment != null) {

	        oldEquipment.setName(newEquipment.getName());
	        oldEquipment.setType(newEquipment.getType());
	        oldEquipment.setRentperday(newEquipment.getRentperday());
	        oldEquipment.setAvailable(newEquipment.isAvailable());
	        oldEquipment.setLocation(newEquipment.getLocation());
	        oldEquipment.setDescription(newEquipment.getDescription());

	        return repo.save(oldEquipment);
	    }

	    return null;
	}

	public String deleteEquipmentbyid(long id) {
		if(repo.existsById(id)) {
			repo.deleteById(id);
			return "Equipment Deleted Successfully";
		}
	return "Equipment not Found";
	}

	public String deleteallEquipment() {
		repo.deleteAll();
		return "All Equipment Deleted Successfully";
	}

	public List<Equipment> getbyLocation(String location) {
		return repo.findByLocation(location);
	}

	public List<Equipment> getbyName(String name) {
		return repo.findByName(name);
	}
	
}
