package dev.arcanus.barberjava.catalog.infra.persistence.model;


import dev.arcanus.barberjava.catalog.domain.entities.BarberService;
import dev.arcanus.barberjava.shared.infra.models.BaseModel;
import jakarta.persistence.*;

import java.math.BigDecimal;


@Table(name = "services")
@Entity
public class BarberServiceModel extends BaseModel {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal price;

    @Column(length = 1400)
    private String description;

    @Column(length = 512)
    private String image_url;

    private Long duration;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barber_id")
    private BarberModel barber;

    protected BarberServiceModel() {}

    public BarberServiceModel(String name, BigDecimal price, String description, String image_url, Long duration) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.image_url = image_url;
        this.duration = duration;
    }

    public BarberServiceModel(Long id, String name, BigDecimal price, String description, String image_url, Long duration) {
        super(id);
        this.name = name;
        this.price = price;
        this.description = description;
        this.image_url = image_url;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public Long getDuration() {
        return duration;
    }

    public void setDuration(Long duration) {
        this.duration = duration;
    }

    public BarberModel getBarber() { return barber; }

    public void setBarber(BarberModel barber) { this.barber = barber; }
}
