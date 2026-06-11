package cibertec.edu.controllers;

import cibertec.edu.repo.ProductoRepository;
import edu.examen.GetProductosRequest;
import edu.examen.GetProductosResponse;
import edu.examen.ProductoSoap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class ProductoEndpoint {

    private static final String NAMESPACE = "http://examen.edu";

    @Autowired
    private ProductoRepository productoRepository;

    @PayloadRoot(namespace = NAMESPACE, localPart = "getProductosRequest")
    @ResponsePayload
    public GetProductosResponse getProductos(@RequestPayload GetProductosRequest request) {
        GetProductosResponse response = new GetProductosResponse();

        productoRepository.findAll().forEach(p -> {
            ProductoSoap ps = new ProductoSoap();
            ps.setId(p.getId());
            ps.setNombre(p.getNombre());
            ps.setPrecio(p.getPrecio());
            response.getProductos().add(ps);
        });

        return response;
    }
}