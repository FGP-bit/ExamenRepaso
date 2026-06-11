package cibertec.edu.repo;

import cibertec.edu.dto.ProductoProjection;
import cibertec.edu.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.List;

public interface ProductoRepository
        extends JpaRepository<Producto, Integer>,
        JpaSpecificationExecutor<Producto> {

    List<ProductoProjection> findAllProjectedBy();
}