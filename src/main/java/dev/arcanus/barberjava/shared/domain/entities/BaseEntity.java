package dev.arcanus.barberjava.shared.domain.entities;

import java.io.Serializable;

public abstract class BaseEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;

    protected BaseEntity() {}

    public BaseEntity(Long id) {
        this.id = id;
    }

    public Long getId() {
        return this.id;
    }

}
