package food.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import food.Food;

public interface FoodRepository extends JpaRepository<Food, Long>{

}
