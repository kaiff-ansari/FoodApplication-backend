package com.food.applicationBackend.payload;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodDTO {

    private Long foodId;
    private String foodName;
    private String description;
    private String image;
    private Double price;

}
