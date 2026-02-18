package negocionasilvia.nasilvia.models.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
public class Product {
    @JsonIgnore
    private int id;
    private String name;
    private double prize;

    public Product(int id, String name, double prize) {
        this.id = id;
        this.name = name;
        this.prize = prize;
    }

    public Product(){

    }
}
