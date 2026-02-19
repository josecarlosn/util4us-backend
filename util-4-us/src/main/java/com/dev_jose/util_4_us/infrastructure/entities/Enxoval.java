package com.dev_jose.util_4_us.infrastructure.entities;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "enxoval")
@Entity
public class Enxoval {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "O campo nome não pode ser nulo")
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull(message = "O campo type não pode ser nulo")
    @Column(name = "type", nullable = false)
    private String type;

    @NotNull(message = "O campo quantidade não pode ser nulo")
    @Min(value = 1, message = "A quantidade deve ser maior que zero")
    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @NotNull(message = "O campo preço não pode ser nulo")
    @DecimalMin(value = "0.0", inclusive = false, message = "O preço deve ser maior que zero")
    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @NotNull(message = "O campo link não pode ser nulo")
    @Column(name = "link", nullable = false, length = 2000)
    private String link;

    @Column(name = "image", length = 2000)
    private String image;

    @Builder.Default
    @Column(name = "was_purchased", nullable = false)
    private Boolean wasPurchased = false;
}
