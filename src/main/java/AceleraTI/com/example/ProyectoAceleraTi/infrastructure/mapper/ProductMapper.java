package AceleraTI.com.example.ProyectoAceleraTi.infrastructure.mapper;


import AceleraTI.com.example.ProyectoAceleraTi.domain.model.Product;
import AceleraTI.com.example.ProyectoAceleraTi.infrastructure.entity.ProductEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;


@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mappings(
            {
                    @Mapping(source = "id" , target = "id"),
                    @Mapping(source = "name" , target = "name"),
                    @Mapping(source = "code" , target = "code"),
                    @Mapping(source = "price" , target = "price"),
                    @Mapping(source = "activo" , target = "activo"),
                    @Mapping(source = "version" , target = "version"),
                    @Mapping(source = "dateCreated" , target = "dateCreated"),
                    @Mapping(source = "dateUpdated" , target = "dateUpdated"),



            }
    )
    Product toProduct(ProductEntity productEntity);
    Iterable<Product> toProductList(Iterable<ProductEntity> productEntities);

    @InheritInverseConfiguration
    ProductEntity toProductEntity (Product product);
    Iterable<ProductEntity> toProductEntityList (Iterable<Product> products);

}
