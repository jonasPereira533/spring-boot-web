package br.com.jonas.Spring_boot_essentials.service;

import br.com.jonas.Spring_boot_essentials.database.model.ProdutoEntity;
import br.com.jonas.Spring_boot_essentials.dto.ProdutoDto;
import br.com.jonas.Spring_boot_essentials.exception.NotFound;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class ProdutoService {

//    criando a lista
    private static final List<ProdutoEntity> PRODUTOS = new ArrayList<>();

    static {
        PRODUTOS.add(ProdutoEntity.builder()
                .id(1)
                .nome("notebook")
                .preco(new BigDecimal(500))
                .quantidade(10)
                .build());

        PRODUTOS.add(ProdutoEntity.builder()
                .id(2)
                .nome("Iphone")
                .preco(new BigDecimal(7000))
                .quantidade(10)
                .build());

        PRODUTOS.add(ProdutoEntity.builder()
                .id(3)
                .nome("mouse")
                .preco(new BigDecimal(500))
                .quantidade(10)
                .build());
    }

//    metodo para listar todos os produtos da lista

    public List<ProdutoEntity> findAll (){
        return new ArrayList<>(PRODUTOS);
    }

    public ProdutoEntity createProduto(ProdutoDto produtoDto) {
        Integer indentificador = PRODUTOS.stream()
                .mapToInt(ProdutoEntity::getId)
                .max()
                .orElse(0) + 1;

        ProdutoEntity novoProduto = ProdutoEntity.builder()
                .id(indentificador)
                .nome(produtoDto.getNome())
                .preco(produtoDto.getPreco())
                .quantidade(produtoDto.getQuantidade())
                .build();

        PRODUTOS.add(novoProduto);

        return novoProduto;
    }

    public ProdutoEntity atualizarProduto(ProdutoDto produtoDto, Integer id) throws NotFound {
        ProdutoEntity produto = PRODUTOS.stream()
                .filter( p -> p.getId().equals(id))
                .findAny()
                .orElseThrow(() -> new NotFound("Produto não encontrado"));

        produto.setNome(produtoDto.getNome());
        produto.setPreco(produtoDto.getPreco());
        produto.setQuantidade(produtoDto.getQuantidade());

        return produto;

    }
    public void removerProduto (Integer id){
        PRODUTOS.removeIf(p -> p.getId().equals(id) );
    }
}
