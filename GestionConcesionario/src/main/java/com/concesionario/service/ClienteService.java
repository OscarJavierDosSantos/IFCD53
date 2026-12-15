package com.concesionario.service;
import com.concesionario.entity.Cliente;
import com.concesionario.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    public Optional<Cliente> buscar(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Cliente guardar(Cliente cliente) {
        return repository.save(cliente);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}