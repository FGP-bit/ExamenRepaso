package cibertec.edu.services;

import cibertec.edu.dto.ProductoProjection;
import cibertec.edu.dto.ProductoRequest;
import cibertec.edu.entity.Producto;
import cibertec.edu.repo.ProductoRepository;
import cibertec.edu.repo.ProductoSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // Endpoint 1 - Agregar
    public Producto agregar(ProductoRequest req) {
        Producto p = new Producto();
        p.setNombre(req.getNombre());
        p.setPrecio(req.getPrecio());
        return productoRepository.save(p);
    }

    // Endpoint 2 - Proyección
    public List<ProductoProjection> listarProyeccion() {
        return productoRepository.findAllProjectedBy();
    }

    // Endpoint 3 - Búsqueda con Specification
    public List<Producto> buscar(String nombre) {
        Specification<Producto> spec = Specification.where(null);
        if (nombre != null && !nombre.isEmpty())
            spec = spec.and(ProductoSpecification.nombreContains(nombre));
        return productoRepository.findAll(spec);
    }
}
