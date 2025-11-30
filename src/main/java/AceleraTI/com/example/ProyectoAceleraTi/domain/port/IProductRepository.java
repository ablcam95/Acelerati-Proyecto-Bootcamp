package AceleraTI.com.example.ProyectoAceleraTi.domain.port;

import AceleraTI.com.example.ProyectoAceleraTi.domain.model.Product;

public interface IProductRepository {
    // listar productos
    Iterable<Product> findByActivoTrue();
    // guardar producto
    Product save(Product product);


}
