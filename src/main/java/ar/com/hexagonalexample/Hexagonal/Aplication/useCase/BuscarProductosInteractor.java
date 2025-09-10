package ar.com.hexagonalexample.Hexagonal.Aplication.useCase;

import ar.com.hexagonalexample.Hexagonal.Domain.Model.Product;
import ar.com.hexagonalexample.Hexagonal.Domain.Repositories.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class BuscarProductosInteractor implements IBuscarProductosInteractor {

    //ME HACE FALTA UN REPOSITORY,
    //@Autowired
    private final ProductRepositoryPort productRepositoryPort;

//    public BuscarProductosInteractor(ProductRepositoryPort productRepositoryPort) {
//        this.productRepositoryPort = productRepositoryPort;
//    }

    @Override
    public Product BuscarProductoByProuductId(String productId) {


        return productRepositoryPort.findProductByProductId(productId);
    }
}
