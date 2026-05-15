package br.com.jonas.Spring_boot_essentials.controller;

import br.com.jonas.Spring_boot_essentials.database.model.ProdutoEntity;
import br.com.jonas.Spring_boot_essentials.dto.ProdutoDto;
import br.com.jonas.Spring_boot_essentials.exception.NotFound;
import br.com.jonas.Spring_boot_essentials.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/v1/produtos")
@RequiredArgsConstructor
public class ProdutoController {

//    injeção de dependencias pelo lombok
    private final ProdutoService produtoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProdutoEntity> FindAll (){
        return produtoService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoEntity createProduct(@RequestBody ProdutoDto produtoDto){
        return produtoService.createProduto(produtoDto);
    }

    @PutMapping ("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoEntity updateProduct (@PathVariable Integer id,
                                        @RequestBody ProdutoDto produtoDto) throws NotFound {
        return produtoService.atualizarProduto(produtoDto, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduto(@PathVariable Integer id){
        produtoService.removerProduto(id);
    }


}
