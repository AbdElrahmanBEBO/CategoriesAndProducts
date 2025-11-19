package org.cap.categoriesandproducts.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name="products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(columnDefinition = "MEDIUMTEXT" , nullable = true)
    private String description;

    @Column(name = "cost_price",  nullable = false)
    private float costPrice;

    @Column(name = "sell_price",  nullable = false)
    private float sellPrice;

    @ManyToOne
    private Category category;
}
