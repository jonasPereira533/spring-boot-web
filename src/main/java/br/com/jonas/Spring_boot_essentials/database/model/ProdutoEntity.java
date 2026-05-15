package br.com.jonas.Spring_boot_essentials.database.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder

//acima temos os construtores, get end set da classe, criados com lombok


public class ProdutoEntity {

    private Integer id ;
    private String nome;
    private BigDecimal preco ;
    private Integer quantidade ;


}

