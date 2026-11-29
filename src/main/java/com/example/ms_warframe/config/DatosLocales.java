package com.example.ms_warframe.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.example.ms_warframe.model.Categoria;
import com.example.ms_warframe.model.Item;
import com.example.ms_warframe.model.Rol;
import com.example.ms_warframe.repository.CategoriaRepository;
import com.example.ms_warframe.repository.ItemRepository;
import com.example.ms_warframe.service.AuthService;

import lombok.RequiredArgsConstructor;

@Component
@Profile("local")
@RequiredArgsConstructor
public class DatosLocales implements ApplicationRunner {

    private final CategoriaRepository categoriaRepository;
    private final ItemRepository itemRepository;
    private final AuthService authService;

    @Override
    public void run(ApplicationArguments args) {
        if (categoriaRepository.count() > 0) {
            return;
        }

        Categoria recursos = crearCategoria("Recursos");
        Categoria accesorios = crearCategoria("Accesorios");
        Categoria criaturas = crearCategoria("Criaturas");

        crearItem("Item 1", recursos, "Lorem ipsum dolor sit amet, consectetur adipiscing elit.", 100, 10);
        crearItem("Item 2", accesorios, "Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.", 200, 5);
        crearItem("Item 3", criaturas, "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris.", 300, 8);

        authService.crearUsuario("vendedor@test.cl", "vendedor123", Rol.VENDEDOR);
        authService.crearUsuario("cliente@test.cl", "cliente123", Rol.CLIENTE);
    }

    private Categoria crearCategoria(String nombre) {
        Categoria categoria = new Categoria();
        categoria.setNombre(nombre);
        return categoriaRepository.save(categoria);
    }

    private void crearItem(String nombre, Categoria categoria, String descripcion, int precio, int stock) {
        Item item = new Item();
        item.setNombre(nombre);
        item.setCategoria(categoria);
        item.setMotivoPocoUso(descripcion);
        item.setPrecioCreditos(precio);
        item.setImagenUrl("https://placehold.co/400x400?text=" + nombre.replace(" ", "+"));
        item.setStock(stock);
        itemRepository.save(item);
    }
}