package com.victor.pedido.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity(name = "produtos")
@NoArgsConstructor
@Getter
public class ProdutoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "preco_venda")
    private Double precoVenda;

    @Column(name = "preco_custo")
    private Double precoCusto;

    @Column(name = "estoque")
    private Integer estoque;
}
