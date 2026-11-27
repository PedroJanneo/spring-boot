package com.example.meu_primeiro_springboot.service;

import com.example.meu_primeiro_springboot.Exceptions.RecursoNaoEncontrado;
import com.example.meu_primeiro_springboot.model.Produto;
import com.example.meu_primeiro_springboot.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
        private final ProdutoRepository produtoRepository;

        public ProdutoService(ProdutoRepository produtoRepository) {
            this.produtoRepository = produtoRepository;
        }

        public List<Produto> listarProdutos() {
            return produtoRepository.findAll();
        }

        public Produto buscarPorId(Long id){
            return produtoRepository.findById(id)
                    .orElseThrow(() -> new RecursoNaoEncontrado("Produto com ID " + id + " não encontrado")); // quando uma excesao é tratada, tem que tirar o opitional
        }

        public Produto salvarProduto(Produto produto){
            return produtoRepository.save(produto);
        }

        public void excluirProduto(Long id){
            if(!produtoRepository.existsById(id)){
                throw new RecursoNaoEncontrado("Produto com ID " + id + " não encontrado");
            }

            produtoRepository.deleteById(id);
        }
}
