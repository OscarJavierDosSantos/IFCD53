package GestionProductos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import  GestionProductos.service.ProductoService;
import GestionProductos.model.Producto;

@Controller
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping("/productos")
    public String listarProductos(Model model) {

        model.addAttribute(
            "productos",
            productoService.obtenerProductos()
        );

        model.addAttribute("nuevoProducto", new Producto());

        return "productos";
    }

    @PostMapping("/productos")
    public String agregarProducto(
            @ModelAttribute("nuevoProducto") Producto producto) {

        productoService.agregarProducto(producto);

        return "redirect:/productos";
    }
}