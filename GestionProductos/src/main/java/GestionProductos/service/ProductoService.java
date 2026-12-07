package GestionProductos.service;


import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

import GestionProductos.model.Producto;


@Service
public class ProductoService {

    private final List<Producto> productos = new ArrayList<>();

    public ProductoService() {
        productos.add(new Producto(1, "Ordenador", 750.00));
        productos.add(new Producto(2, "Teclado", 25.50));
        productos.add(new Producto(3, "Ratón", 15.00));
        productos.add(new Producto(4, "Monitor", 180.00));
    }

    public List<Producto> obtenerProductos() {
        return productos;
    }

    public void agregarProducto(Producto producto) {

        int nuevoId = productos.stream()
                .mapToInt(Producto::getId)
                .max()
                .orElse(0) + 1;

        producto.setId(nuevoId);

        productos.add(producto);
    }
}