package br.com.fiapbank.domain.entity;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public abstract class BaseEntity {

    protected UUID id;
    protected LocalDate criadoEm;

    protected BaseEntity () {
        this.id = UUID.randomUUID();
        this.criadoEm = LocalDate.now();
    }

    public UUID getId() {
        return id;
    }

    public LocalDate getCriadoEm() {
        return criadoEm;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        BaseEntity that = (BaseEntity) o;

        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
