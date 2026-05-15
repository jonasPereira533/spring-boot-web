package br.com.jonas.Spring_boot_essentials.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder

//acima temos os construtores, get end set da classe, criados com lombok


public class ProdutoDto {


    private String nome;
    private BigDecimal preco ;
    private Integer quantidade ;


}

