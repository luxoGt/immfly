package com.challenge.immfly.infrastructure.persistance.jpa;


import jakarta.persistence.*;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import static com.challenge.immfly.infrastructure.persistance.jpa.CategoryJpaEntity.CATEGORIES_TABLE_NAME;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
@Entity
@Table(name = CATEGORIES_TABLE_NAME)
public class CategoryJpaEntity extends AbstractJpaPersistableEntity {

    public static final String CATEGORIES_TABLE_NAME = "CATEGORIES";

    @Id
    @Column(name = "id")
    private UUID id;

    @NotNull
    @Column(name = "name")
    private String name;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parent_id")
    private CategoryJpaEntity category;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CategoryJpaEntity> categories;
}
