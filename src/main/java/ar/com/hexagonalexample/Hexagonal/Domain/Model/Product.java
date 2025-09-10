package ar.com.hexagonalexample.Hexagonal.Domain.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
//@Builder No utilizar si no es requerido, debido a que expone puntos de entrada que no necesito y/o aplico
public class Product {
    //DDD name, description, price, currency
    private String productId;
    private String name;
    private String description;

    //AGREGAR VALIDACIONES DE NEGOCIO
    @NotNull
    @Min(value = 0, message = "El Precio debe ser mayor a 0")
    private BigDecimal price;

    @NotNull
    @Pattern(regexp = "[$]", message = "Solo se permite la moneda de Peso Argentino $")
    private String currency;


}
