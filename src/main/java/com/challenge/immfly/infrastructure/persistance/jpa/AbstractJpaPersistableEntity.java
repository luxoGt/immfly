package com.challenge.immfly.infrastructure.persistance.jpa;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.Instant;

@MappedSuperclass
@AllArgsConstructor
@NoArgsConstructor
@Getter
public abstract class AbstractJpaPersistableEntity implements Serializable {

    @Version
    @Column(name = "version")
    private Integer version;

    @Column(name = "create_date_time")
    @Convert(converter = InstantPrecisionConverter.class)
    private Instant createDateTime;

    @Column(name = "update_date_time")
    @Convert(converter = InstantPrecisionConverter.class)
    private Instant updateDateTime;

    @PrePersist
    public void onCreate() {
        if (createDateTime == null) {
            this.createDateTime = Instant.now();
        }
        this.updateDateTime = this.createDateTime;
    }

    @PreUpdate
    public void onUpdate() {
        final Instant now = Instant.now();
        if (this.createDateTime == null) {
            this.createDateTime = now;
        }
        this.updateDateTime = now;
    }
}
