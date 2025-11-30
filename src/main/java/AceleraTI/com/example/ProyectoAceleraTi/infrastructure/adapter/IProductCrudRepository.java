package AceleraTI.com.example.ProyectoAceleraTi.infrastructure.adapter;

import AceleraTI.com.example.ProyectoAceleraTi.infrastructure.entity.ProductEntity;
import org.springframework.data.repository.CrudRepository;

public interface IProductCrudRepository extends CrudRepository<ProductEntity,Integer> {
}
