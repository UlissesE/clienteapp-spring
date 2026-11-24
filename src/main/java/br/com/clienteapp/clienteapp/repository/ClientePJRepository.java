package br.com.clienteapp.clienteapp.repository;

import br.com.clienteapp.clienteapp.model.ClientePJ;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientePJRepository extends JpaRepository<ClientePJ, Long> {
    Optional<ClientePJ> findByCnpj(String cnpj);
}
