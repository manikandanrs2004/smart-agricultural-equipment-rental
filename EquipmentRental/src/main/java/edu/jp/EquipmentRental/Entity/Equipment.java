package edu.jp.EquipmentRental.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "Equipment")
public class Equipment {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
	private long id;
    @Size(min=3,max = 50,message = "Equipment name must be between 2 and 50 characters")
    @NotBlank(message = "Equipment name is required")
	private String name;
	@NotBlank(message = "Type name is required")
	private String type;
	@Positive(message = "Rental price must be grater than 0")
	private double rentperday;
	private boolean available;
	@NotBlank(message = "Location name is required")
	private String location;
	@Size(max = 200,message = "Description cannot exceed 200 characters")
	private String description;
}
