package com.atyjava.api_produtos.repository;

import com.atyjava.api_produtos.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
