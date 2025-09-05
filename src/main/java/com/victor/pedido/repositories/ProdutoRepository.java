package com.victor.pedido.repositories;

import com.victor.pedido.entities.ProdutoEntity;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;

@Registered
public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> {
}
