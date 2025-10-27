package com.example.sskgt.core.model;

import com.example.sskgt.core.enums.FuelType;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "fuel_records",
        indexes = {
                @Index(name = "idx_fuel_vehicle", columnList = "vehicle_id"),
                @Index(name = "idx_fuel_date", columnList = "fuel_date")
        }
)
public class FuelRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(name = "fuel_date", nullable = false)
    private LocalDate fuelDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "fuel_type", nullable = false, length = 20)
    private FuelType fuelType;

    @Column(name = "quantity_liters", nullable = false, precision = 6, scale = 2)
    private BigDecimal quantityLiters;

    @Column(name = "price_per_liter", precision = 6, scale = 2)
    private BigDecimal pricePerLiter;

    @Column(name = "total_amount", precision = 8, scale = 2)
    private BigDecimal totalAmount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filled_by")
    private Employee filledBy; // optional

    @Column(name = "odometer_reading", precision = 8, scale = 2)
    private BigDecimal odometerReading;

    @Column(name = "remarks")
    private String remarks;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // ---- getters & setters ----
    public Long getId() { return id; }

    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    public LocalDate getFuelDate() { return fuelDate; }
    public void setFuelDate(LocalDate fuelDate) { this.fuelDate = fuelDate; }

    public FuelType getFuelType() { return fuelType; }
    public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }

    public BigDecimal getQuantityLiters() { return quantityLiters; }
    public void setQuantityLiters(BigDecimal quantityLiters) { this.quantityLiters = quantityLiters; }

    public BigDecimal getPricePerLiter() { return pricePerLiter; }
    public void setPricePerLiter(BigDecimal pricePerLiter) { this.pricePerLiter = pricePerLiter; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public Employee getFilledBy() { return filledBy; }
    public void setFilledBy(Employee filledBy) { this.filledBy = filledBy; }

    public BigDecimal getOdometerReading() { return odometerReading; }
    public void setOdometerReading(BigDecimal odometerReading) { this.odometerReading = odometerReading; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}
