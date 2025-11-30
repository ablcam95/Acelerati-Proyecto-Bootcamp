package AceleraTI.com.example.ProyectoAceleraTi.infrastructure.adapter;


import AceleraTI.com.example.ProyectoAceleraTi.domain.model.Product;
import AceleraTI.com.example.ProyectoAceleraTi.domain.port.IProductRepository;
import AceleraTI.com.example.ProyectoAceleraTi.infrastructure.mapper.ProductMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@AllArgsConstructor
public class ProductCrudRepositoryImpl implements IProductRepository {

    private final IProductCrudRepository iProductCrudRepository;
    private final ProductMapper productMapper;


    @Override
    public Iterable<Product> findByActivoTrue() {
        return productMapper.toProductList(iProductCrudRepository.findAll());
    }

    @Override
    public Product save(Product product) {
        return productMapper.toProduct(iProductCrudRepository.save(productMapper.toProductEntity(product)));
    }

}
