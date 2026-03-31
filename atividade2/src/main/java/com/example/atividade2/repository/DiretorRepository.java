package com.example.atividade2.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.atividade2.models.Diretor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DiretorRepository extends JpaRepository<Diretor, Long> {

    // metodo de retorno de diretor comecando com
    List<Diretor> findByNomeStartingWith(String texto);

    // metodo de retorno de id especifico do diretor com query e left join fetch
    @Query("SELECT d FROM Diretor d LEFT JOIN FETCH d.filmes WHERE d.id = :id")
    Diretor findByIdWithFilmes(@Param("id") Long id);
}
