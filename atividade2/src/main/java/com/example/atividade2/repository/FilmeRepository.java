package com.example.atividade2.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.atividade2.models.Filme;

public interface FilmeRepository extends JpaRepository<Filme, Long> {
    //metodo de retorno de filme maior que
    List<Filme> findByDuracaoGreaterThan(int duracao);
    //metodo de retorno de filme menor ou igual
    List<Filme> findByDuracaoLessThanEqual(int duracao);
    //metodo de retorno de filme comecando com
    List<Filme> findByTituloStartingWith(String texto);
}
