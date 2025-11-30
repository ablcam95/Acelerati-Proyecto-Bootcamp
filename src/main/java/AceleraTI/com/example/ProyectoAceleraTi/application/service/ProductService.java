package AceleraTI.com.example.ProyectoAceleraTi.application.service;



import AceleraTI.com.example.ProyectoAceleraTi.domain.model.Product;
import AceleraTI.com.example.ProyectoAceleraTi.domain.port.IProductRepository;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;


@AllArgsConstructor
public class ProductService {

    private final IProductRepository iProductRepository;


    public Product save(Product product) {

        return iProductRepository.save(product);
    }

    public @Nullable Iterable<Product> findByActivoTrue() {
        return iProductRepository.findByActivoTrue();
    }
}
