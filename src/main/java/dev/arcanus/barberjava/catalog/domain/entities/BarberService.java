package dev.arcanus.barberjava.catalog.domain.entities;

import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.shared.domain.entities.BaseEntity;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberIllegalArgumentException;

import java.time.Duration;
import java.util.Objects;

public class BarberService extends BaseEntity {

    private String name;
    private PriceVO price;
    private String description;
    private String image;
    private Duration duration;

    public BarberService() {
    }

    public BarberService(String name, PriceVO price, String description, String image, Duration duration) {
        if (name == null || name.isBlank()) throw new BarberIllegalArgumentException("Nome do serviço é obrigatório");
        this.name = name;
        this.price = price;
        this.description = description;
        this.image = image;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public PriceVO getPrice() {
        return price;
    }

    public void setPrice(PriceVO price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Duration getDuration() {
        return duration;
    }

    public void setDuration(Duration duration) {
        this.duration = duration;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BarberService that = (BarberService) o;
        return Objects.equals(name, that.name) && Objects.equals(price, that.price) && Objects.equals(description, that.description) && Objects.equals(image, that.image) && Objects.equals(duration, that.duration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, description, image, duration);
    }

    @Override
    public String toString() {
        return "BarberService{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", image='" + image + '\'' +
                ", duration=" + duration +
                '}';
    }
}
