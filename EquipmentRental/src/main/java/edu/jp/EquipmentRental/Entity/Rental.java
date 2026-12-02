package edu.jp.EquipmentRental.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Entity
@Data
public class Rental {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotNull(message = "Rental date is required")
    @FutureOrPresent(message = "Rental date cannot be in the past")
    @Column(nullable = false)
    private LocalDate rentalDate;
    @NotNull(message = "Return date is required")
    @Column(nullable = false)
    private LocalDate returnDate;
    @PositiveOrZero(message = "Total days cannot be negative")
    @Column(nullable = false)
    private int totalDays;
    //@NotNull(message = "Total amount cannot be null")
    @PositiveOrZero(message = "Total amount cannot be negative")
    @Column(nullable = false)
    private BigDecimal totalAmount;
    //@NotNull(message = "Rental status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RentalStatus status;
    
    @NotNull(message = "Customer is required")
    @ManyToOne
    @JoinColumn(
            name = "customer_id",
            nullable = false
    )
    private Customer customer;

    @NotNull(message = "Equipment is required")
    @ManyToOne
    @JoinColumn(
            name = "equipment_id",
            nullable = false
    )
    private Equipment equipment;
}
