package ar.com.hexagonalexample.common;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class ProductDto {
    private String productId;
    private String name;
    private String description;
    private BigDecimal price;
    private String currency;
}
