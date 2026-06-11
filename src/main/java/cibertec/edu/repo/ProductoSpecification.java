package cibertec.edu.repo;

import cibertec.edu.entity.Producto;
import org.springframework.data.jpa.domain.Specification;

public final class ProductoSpecification {
    public static Specification<Producto> nombreContains(String nombre) {
        return (root, query, cb) ->
                cb.like(cb.upper(root.get("nombre")), "%" + nombre.toUpperCase() + "%");
    }
}
