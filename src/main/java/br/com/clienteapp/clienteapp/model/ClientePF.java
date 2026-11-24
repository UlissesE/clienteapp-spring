package br.com.clienteapp.clienteapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.Period;

@Entity
@SuperBuilder(toBuilder = true)
@DiscriminatorValue(value = "PF")
@NoArgsConstructor @AllArgsConstructor
public class ClientePF extends Cliente {

    @NotBlank(message = "CPF é obrigatório")
    @Size(min = 11, max = 11, message = "CPF deve ter 11 dígitos")
    @Column(nullable = false, unique = true, length = 11)
    @Getter
    @Setter
    private String cpf;

    @Override
    public String getDocumento() {
        return "CPF: " + cpf;
    }

    @Override
    public String getResumo() {
        int idade = Period.between(LocalDate.from(getDataNascimento()), LocalDate.now()).getYears();
        return String.format("%-30s | CPF: %-19s | Idade: %d anos | Email: %s",
                getNome(), cpf, idade, getEmail());
    }
}
