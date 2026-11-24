package br.com.clienteapp.clienteapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "clientes")
@SuperBuilder(toBuilder = true)
@DiscriminatorColumn(name = "tipo")
@Getter @NoArgsConstructor @AllArgsConstructor @Inheritance(strategy = InheritanceType.JOINED)
public abstract class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    @Setter
    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    @Column(nullable = false, unique = true)
    private String email;

    @Setter
    @NotBlank(message = "Telefone é obrigatório")
    @Size(max = 12, message = "Telefone deve ter no máximo 12 caracteres")
    @Column(nullable = false, length = 12)
    private String telefone;

    @Setter
    @NotNull(message = "Data de Nascimento é obrigatória")
    @Past
    @Column(nullable = false)
    private LocalDate dataNascimento;

    @Setter
    @Column(nullable = false)
    @Builder.Default
    private Boolean ativo = true;

    @Column(updatable = false)
    private LocalDateTime criadoEm;

    @PrePersist
    public void prePersist() {
        this.criadoEm = LocalDateTime.now();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Cliente cliente)) return false;
        return Objects.equals(id, cliente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public abstract String getDocumento();
    public abstract String getResumo();
}
