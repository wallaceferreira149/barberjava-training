package dev.arcanus.barberjava.catalog.domain.entities;

import dev.arcanus.barberjava.catalog.domain.value_objects.PriceVO;
import dev.arcanus.barberjava.shared.domain.entities.BaseEntity;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberIllegalArgumentException;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Objects;

public class    BarberService extends BaseEntity {

    private String name;
    private PriceVO price;
    private String description;
    private String image_url;
    private Duration duration;

    public BarberService() {
    }

    public BarberService(String name, PriceVO price, String description, String image_url, Duration duration) {
        if (name == null || name.isBlank()) throw new BarberIllegalArgumentException("Nome do serviço é obrigatório");
        if (duration.toMinutes() < 5) throw new BarberIllegalArgumentException("A duração mínima do serviço é de 5 minutos");
        this.name = name;
        this.price = (price != null) ? price : PriceVO.ZERO;
        this.description = description;
        this.image_url = image_url;
        this.duration = duration;
    }

    public BarberService(Long id, String name, PriceVO price, String description, String image_url, Duration duration) {
        super(id);
        if (name == null || name.isBlank()) throw new BarberIllegalArgumentException("Nome do serviço é obrigatório");
        if (duration.toMinutes() < 5) throw new BarberIllegalArgumentException("A duração mínima do serviço é de 5 minutos");
        this.name = name;
        this.price = (price != null) ? price : PriceVO.ZERO;
        this.description = description;
        this.image_url = image_url;
        this.duration = duration;
    }

    public BarberService update(String name, BigDecimal price, String description, String imageUrl, Long duration) {
        // 1. Validação de Nome (Regra: Nome nunca pode ser vazio na atualização)
        if (name != null && !name.isBlank()) {
            this.name = name;
        }

        // 2. Validação de Preço (Regra: Preço nunca pode ser negativo ou zero)
        this.price = new PriceVO(price);

        // 3. Validação de Duração (Regra: Mínimo de 5 minutos para qualquer serviço)
        if (duration != null) {
            Duration durationType = Duration.ofMinutes(duration);

            if (durationType.toMinutes() < 5) {
                throw new BarberIllegalArgumentException("A duração mínima do serviço é de 5 minutos");
            }
            this.duration = durationType;
        }

        // 4. Campos Opcionais (Podem ser nulos ou vazios se o negócio permitir)
        this.description = description;
        this.image_url = imageUrl;

        return this;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public PriceVO getPrice() {
        return this.price;
    }

    public void setPrice(PriceVO price) {
        this.price = (price != null) ? price : PriceVO.ZERO;;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image_url;
    }

    public void setImage(String image_url) {
        this.image_url = image_url;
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
        return Objects.equals(name, that.name) && Objects.equals(price, that.price) && Objects.equals(description, that.description) && Objects.equals(image_url, that.image_url) && Objects.equals(duration, that.duration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, description, image_url, duration);
    }

    @Override
    public String toString() {
        return "BarberService{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", image_url='" + image_url + '\'' +
                ", duration=" + duration +
                '}';
    }
}
