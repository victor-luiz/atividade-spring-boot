package com.victor.pedido.repositories;

import com.victor.pedido.entities.PessoaEntity;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;

@Registered
public interface PessoaRepository extends JpaRepository<PessoaEntity, Long> {
}
