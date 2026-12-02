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

import edu.jp.EquipmentRental.Entity.Equipment;
import edu.jp.EquipmentRental.service.Equipmentservice;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/Equipment")
public class EquipmentController {

	@Autowired
	Equipmentservice ser;
	
	@PostMapping("/Addone")
	public Equipment addEquipment(@Valid @RequestBody Equipment e) {
		return ser.addEquipment(e);
	}
	@PostMapping("/Addall")
	public List<Equipment> addAllEquipment(@RequestBody List<Equipment> e){
		return ser.addAllEquipment(e);
	}
	@GetMapping("/Getall")
	public List<Equipment> findAll(){
		return ser.findAll();
	}
	@GetMapping("/GetByID/{id}")
	public Equipment findEquipment(@PathVariable long id) {
		return ser.findEquipment(id);
	}
	
	@PutMapping("/UpdateByID{id}")
	public Equipment updateEquipment(@PathVariable long id,@RequestBody Equipment equipment) {
		return ser.updateEquipment(id, equipment);
	}
	@DeleteMapping("/DeleteEquipmentById{id}")
	public String deleteEquipmentbyid(@PathVariable long id) {
		return ser.deleteEquipmentbyid(id);
	}
	@DeleteMapping("/DeleteAllEquipment")
	public String deleteallEquipment() {
		return ser.deleteallEquipment();
	}
	@GetMapping("/Location{location}")
	public List<Equipment> getbyLocation(@PathVariable String location){
		return ser.getbyLocation(location);
	}
	@GetMapping("/FindByName{name}")
	public List<Equipment> getbyName(@PathVariable String name){
		return ser.getbyName(name);
	}
	
}
