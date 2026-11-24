package br.com.clienteapp.clienteapp.repository;

import br.com.clienteapp.clienteapp.model.ClientePF;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientePFRepository extends JpaRepository<ClientePF, Long> {
    Optional<ClientePF> findByCpf(String cpj);
}
