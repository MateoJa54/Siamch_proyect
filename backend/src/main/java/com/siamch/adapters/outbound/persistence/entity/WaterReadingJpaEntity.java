package com.siamch.adapters.outbound.persistence.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "readings")
public class WaterReadingJpaEntity {
    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID stationId;

    @Column(nullable = false)
    private Instant timestamp;

    @Column(nullable = false)
    private BigDecimal ph;

    @Column(nullable = false)
    private BigDecimal temperature;

    @Column(nullable = false)
    private BigDecimal turbidity;

    @Column(nullable = false)
    private BigDecimal dissolvedOxygen;

    @Column(nullable = false)
    private BigDecimal conductivity;

    @Column(nullable = false)
    private BigDecimal tds;

    @Column(nullable = false)
    private BigDecimal freeChlorine;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getStationId() { return stationId; }
    public void setStationId(UUID stationId) { this.stationId = stationId; }
    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
    public BigDecimal getPh() { return ph; }
    public void setPh(BigDecimal ph) { this.ph = ph; }
    public BigDecimal getTemperature() { return temperature; }
    public void setTemperature(BigDecimal temperature) { this.temperature = temperature; }
    public BigDecimal getTurbidity() { return turbidity; }
    public void setTurbidity(BigDecimal turbidity) { this.turbidity = turbidity; }
    public BigDecimal getDissolvedOxygen() { return dissolvedOxygen; }
    public void setDissolvedOxygen(BigDecimal dissolvedOxygen) { this.dissolvedOxygen = dissolvedOxygen; }
    public BigDecimal getConductivity() { return conductivity; }
    public void setConductivity(BigDecimal conductivity) { this.conductivity = conductivity; }
    public BigDecimal getTds() { return tds; }
    public void setTds(BigDecimal tds) { this.tds = tds; }
    public BigDecimal getFreeChlorine() { return freeChlorine; }
    public void setFreeChlorine(BigDecimal freeChlorine) { this.freeChlorine = freeChlorine; }
}
