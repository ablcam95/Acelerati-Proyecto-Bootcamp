package AceleraTI.com.example.ProyectoAceleraTi.infrastructure.rest;

import AceleraTI.com.example.ProyectoAceleraTi.application.service.ProductService;
import AceleraTI.com.example.ProyectoAceleraTi.domain.model.Product;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/admin/products")
@AllArgsConstructor
public class ProductController {
    private final ProductService productService;
    
    @PostMapping
    public ResponseEntity<Product> save(@RequestParam(value = "id",required = false) Integer id,
                                        @RequestParam("code") String code,
                                        @RequestParam("name") String name,
                                        @RequestParam("price") BigDecimal price,
                                        @RequestParam("activo") Boolean activo) {

        Product product = new Product();
        product.setId(id);
        product.setCode(code);
        product.setName(name);
        product.setPrice(price);
        product.setActivo(activo);
        Product savedProduct = productService.save(product);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);

    }

    @GetMapping
    public ResponseEntity<Iterable<Product>> findAll (){
        return ResponseEntity.
                ok(productService.
                        findByActivoTrue());
    }

}
