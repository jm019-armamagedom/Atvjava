package com.atyjava.api_produtos.controller;

import com.atyjava.api_produtos.model.Rele;
import com.atyjava.api_produtos.repository.ReleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reles")
public class ReleController {

    private final ReleRepository repository;

    public ReleController(ReleRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Rele criar(@RequestBody Rele rele) {
        return repository.save(rele);
    }

    @GetMapping
    public List<Rele> listar() {
        return repository.findAll();
    }
}
