package com.food.applicationBackend.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "foods")
@ToString(exclude = "category")
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long foodId;

    @NotBlank
    @Size(min = 3, message = "description at least 3 characters")
    private String foodName;

    @NotBlank
    @Size(min = 5, message = "description at least 5 characters")
    private String description;

    @NotBlank
    private String image;

    private Double price;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
