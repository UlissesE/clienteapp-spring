package br.com.clienteapp.clienteapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@DiscriminatorValue(value = "PJ")
@SuperBuilder(toBuilder = true)
@NoArgsConstructor @AllArgsConstructor @Getter @Setter
public class ClientePJ extends Cliente {

    @NotBlank(message = "CNPJ é obrigatório")
    @Size(min = 14, max = 14, message = "CNPJ deve ter 14 dígitos")
    @Column(nullable = false, unique = true, length = 14)
    private String cnpj;

    @NotBlank(message = "Razão Social é obrigatória")
    @Column(nullable = false)
    private String razaoSocial;

    @NotBlank(message = "Nome Fantasia é obrigatório")
    @Column(nullable = false)
    private String nomeFantasia;

    @Override
    public String getDocumento() {
        return "CNPJ: " + cnpj;
    }

    @Override
    public String getResumo() {
        return String.format("%-30s | CNPJ: %-18s | Fantasia: %-20s | Email: %s", getRazaoSocial(), cnpj, nomeFantasia, getEmail());
    }
}
