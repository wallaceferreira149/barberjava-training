package dev.arcanus.barberjava.catalog.infra.persistence.model;

import dev.arcanus.barberjava.shared.infra.models.BaseModel;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "barbers")
public class BarberModel extends BaseModel {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phone;

    /**
     * Relacionamento Um-para-Muitos.
     * mappedBy: indica o campo 'barber' na classe BarberServiceModel que é o dono da relação.
     * cascade: ALL garante que ao salvar/deletar o barbeiro, os serviços sejam afetados.
     * orphanRemoval: true remove serviços do banco se eles forem retirados da lista.
     */
    @OneToMany(mappedBy = "barber", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<BarberServiceModel> services = new ArrayList<>();

    protected BarberModel(){}


    // Construtor para Novos Registros (sem ID)
    public BarberModel(String name, String phone, List<BarberServiceModel> services) {
        super();
        this.name = name;
        this.phone = phone;
        this.services = services != null ? services : new ArrayList<>();
    }

    // Construtor para Reconstrução (com ID - vindo do Mapper)
    public BarberModel(Long id, String name, String phone, List<BarberServiceModel> services) {
        super(id);
        this.name = name;
        this.phone = phone;
        this.services = services != null ? services : new ArrayList<>();
    }

    // Getters e Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public List<BarberServiceModel> getServices() { return services; }
    public void setServices(List<BarberServiceModel> services) { this.services = services; }
}
