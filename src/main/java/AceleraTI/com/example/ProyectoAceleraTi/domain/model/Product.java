package AceleraTI.com.example.ProyectoAceleraTi.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private Integer id;
    private String name;
    private String code;
    private BigDecimal price;
    private Boolean activo;
    private Long version;
    private LocalDateTime dateCreated;
    private LocalDateTime dateUpdated;

}
