package food.DTO;

import food.Food;

public record FoodRespondeDTO(Long id, String title, String image, Integer price) {
    public FoodRespondeDTO(Food food){
        this(food.getId(),food.getTitle(),food.getImage(),food.getPrice());
    }
}
