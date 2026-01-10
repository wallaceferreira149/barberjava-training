package dev.arcanus.barberjava.catalog.domain.entities;

import dev.arcanus.barberjava.shared.domain.entities.BaseEntity;
import dev.arcanus.barberjava.shared.domain.exceptions.BarberIllegalArgumentException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Barber extends BaseEntity {

    private String name;
    private String phone;
    // Agora trabalhamos com a Entidade, não apenas o ID
    private List<BarberService> services = new ArrayList<>();

    public Barber() {
    }

    public Barber(String name, String phone, List<BarberService> services) {
        setName(name);
        setPhone(phone);
        setServices(services);
    }

    public Barber(Long id, String name, String phone, List<BarberService> services) {
        super(id);
        setName(name);
        setPhone(phone);
        setServices(services);
    }

    // Comportamento de Negócio: Adicionar serviço validando regras
    public void addService(BarberService service) {
        if (service == null) {
            throw new BarberIllegalArgumentException("O serviço a ser adicionado não pode ser nulo");
        }
        // Exemplo de regra de negócio: não permitir duplicatas por nome no mesmo barbeiro
        boolean alreadyExists = this.services.stream()
                .anyMatch(s -> s.getName().equalsIgnoreCase(service.getName()));

        if (alreadyExists) {
            throw new BarberIllegalArgumentException("Este barbeiro já possui o serviço: " + service.getName());
        }

        this.services.add(service);
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new BarberIllegalArgumentException("Nome do barbeiro é obrigatório");
        }
        this.name = name;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            throw new BarberIllegalArgumentException("Telefone do barbeiro é obrigatório");
        }
        String cleanedPhone = phone.replaceAll("\\D", "");
        if (cleanedPhone.length() < 10 || cleanedPhone.length() > 11) {
            throw new BarberIllegalArgumentException("Telefone inválido");
        }
        this.phone = cleanedPhone;
    }

    public void setServices(List<BarberService> services) {
        // Garante que a lista nunca seja nula internamente
        this.services = (services != null) ? new ArrayList<>(services) : new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public List<BarberService> getServices() {
        // Retorna lista imutável: proteção contra manipulação externa (getServices().add(...))
        return Collections.unmodifiableList(services);
    }

    // No Domínio, o equals/hashCode deve focar na Identidade (ID)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Barber barber)) return false;
        if (getId() == null || barber.getId() == null) return false;
        return Objects.equals(getId(), barber.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public String toString() {
        return "Barber{" +
                "id=" + getId() +
                ", name='" + name + '\'' +
                ", servicesCount=" + services.size() +
                '}';
    }
}
