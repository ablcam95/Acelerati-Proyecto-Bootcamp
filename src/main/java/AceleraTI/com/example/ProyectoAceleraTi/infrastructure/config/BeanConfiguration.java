package AceleraTI.com.example.ProyectoAceleraTi.infrastructure.config;

import AceleraTI.com.example.ProyectoAceleraTi.application.service.ProductService;
import AceleraTI.com.example.ProyectoAceleraTi.domain.port.IProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    @Bean
    public ProductService productService(IProductRepository iProductRepository) {
        return new ProductService(iProductRepository);
    }
}
