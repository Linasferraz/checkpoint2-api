package br.com.fiap.checkpoint2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Nome do cliente é obrigatório")
    private String clienteNome;

    private LocalDate dataPedido;

    @Positive(message = "Valor deve ser positivo")
    private double valorTotal;

    @PrePersist
    public void prePersist() {
        if (dataPedido == null) {
            dataPedido = LocalDate.now();
        }
    }
}
