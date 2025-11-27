package com.huahuacuna.model;

import jakarta.persistence.*;
import lombok.Data; // Si usas Lombok. Si no, genera Getters y Setters manuales
import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(name = "children")
@Data // Genera getters, setters, toString, etc.
public class Child {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private LocalDate birthDate;

    // Calculamos la edad automáticamente, no se guarda en BD
    @Transient
    public int getAge() {
        return Period.between(this.birthDate, LocalDate.now()).getYears();
    }

    @Column(columnDefinition = "TEXT")
    private String story; // Biografía del niño

    private String imageUrl; // URL de la foto

    @Enumerated(EnumType.STRING)
    private ChildStatus status = ChildStatus.AVAILABLE;
}