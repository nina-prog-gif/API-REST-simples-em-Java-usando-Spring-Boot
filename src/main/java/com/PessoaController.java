package com;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api")
public class PessoaController {    
    
    private static List<Pessoa> pessoas = new ArrayList<>();
    private static Long proximoId = 1L;

    @GetMapping("/pessoas")
    public List<Pessoa> listarPessoas() {
        return pessoas;
    }

    @PostMapping("/pessoas")
    public Pessoa criarPessoa(@RequestBody Pessoa pessoa) {
        pessoa.setId(proximoId++);
        pessoas.add(pessoa);
        return pessoa;
    }

    @PutMapping("/pessoas/{id}")
    public ResponseEntity<Pessoa> atualizarPessoa(@PathVariable Long id, @RequestBody Pessoa pessoa) {
        for (int i = 0; i < pessoas.size(); i++) {
            Pessoa p = pessoas.get(i);
            if (p.getId() != null && p.getId().equals(id)) {
                p.setNome(pessoa.getNome());
                p.setId(pessoa.getId());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/pessoas/{id}")
    public ResponseEntity<Void> deletarPessoa(@PathVariable Long id) {
        for (int i = 0; i < pessoas.size(); i++) {
            Pessoa p = pessoas.get(i);
            if (p.getId() != null && p.getId().equals(id)) {
                pessoas.remove(i);
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.notFound().build();
    }

}

//ROTA: PUT HTTP://localhost:9090/api/pessoas/1
// @PutMapping("/pessoas/{id}")
//public String atualizarPessoa(@PathVariable int id, @RequstBody Pessoa pessoaAtualizada) {
// for(Pessoa pessoa : pessoas) {
// if (pessoa.get.Id() == id) {
//  pessoa.setNome(pessoaAtualizada.getNome();
//  pessoa.setIdade(pessoaAtualizada.getIdade();
//  return "Pessoa atualizada!";))}}}
// return "Pessoa não encontrada!";