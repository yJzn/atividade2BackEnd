package com.example.atividade2;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.atividade2.models.Diretor;
import com.example.atividade2.models.Filme;
import com.example.atividade2.repository.DiretorRepository;
import com.example.atividade2.repository.FilmeRepository;

@SpringBootApplication
public class Atividade2Application {

	public static void main(String[] args) {
		SpringApplication.run(Atividade2Application.class, args);
	}

	@Bean
	public CommandLineRunner init(@Autowired FilmeRepository filmeRepository, @Autowired DiretorRepository diretorRepository) {
		
		return args -> {

			System.out.println("**INSERINDO DIRETORES**");

			Diretor diretor1 = new Diretor(null, "Chris Columbus");
			Diretor diretor2 = new Diretor(null, "Peter Jackson");
			Diretor diretor3 = new Diretor(null, "Alfonso Cuarón");

			diretor1 = diretorRepository.save(diretor1);
			diretor2 = diretorRepository.save(diretor2);
			diretor3 = diretorRepository.save(diretor3);

			System.out.println("**INSERINDO FILMES**");

			// criando filmes e associando diretores
			Filme filme1 = new Filme(null, "Harry Potter e a Pedra Filosofal", 152);
			filme1.setDiretor(diretor1);
			Filme filme2 = new Filme(null, "O Senhor dos Anéis: A Sociedade do Anel", 178);
			filme2.setDiretor(diretor2);
			Filme filme3 = new Filme(null, "Harry Potter e a Câmara Secreta", 161);
			filme3.setDiretor(diretor1);
			Filme filme4 = new Filme(null, "O Senhor dos Anéis: As Duas Torres", 179);
			filme4.setDiretor(diretor2);
			Filme filme5 = new Filme(null, "Harry Potter e o Prisioneiro de Azkaban", 142);
			filme5.setDiretor(diretor3);
			
			//salvando os filmes e associando os diretores
			filme1 = filmeRepository.save(filme1);
			filme2 = filmeRepository.save(filme2);
			filme3 = filmeRepository.save(filme3);
			filme4 = filmeRepository.save(filme4);
			filme5 = filmeRepository.save(filme5);

			//filme com duracao maior que 160 minutos
			List<Filme> filmes = filmeRepository.findByDuracaoGreaterThan(160);
			System.out.println("FILMES COM A DURAÇÃO MAIOR QUE 160 MINUTOS: ");
			filmes.forEach(filme -> System.out.println(filme.getTitulo() + " " + filme.getDuracao() + " minutos"));

			//filme com duracao menor ou igual a 160 minutos
			filmes = filmeRepository.findByDuracaoLessThanEqual(160);
			System.out.println("\nFILMES COM A DURAÇÃO MENOR OU IGUAL A 160 MINUTOS: ");
			filmes.forEach(filme -> System.out.println(filme.getTitulo() + " " +filme.getDuracao() + " minutos"));

			//filme com titulo começando com "Harry"
			filmes = filmeRepository.findByTituloStartingWith("Harry");
			System.out.println("\nFILMES COM TÍTULO COMEÇANDO COM 'HARRY': ");
			filmes.forEach(filme -> System.out.println(filme.getTitulo() + " " + filme.getDuracao() + " minutos"));

			//teste dos diretores
			//diretores com nome começando com chris
			List<Diretor> diretores = diretorRepository.findByNomeStartingWith("Chris");
			System.out.println("\nDIRETORES COM NOME COMEÇANDO COM 'CHRIS': ");
			diretores.forEach(diretor -> System.out.println(diretor.getNome()));

			//diretor com id especifico e filmes associados
			Diretor diretor = diretorRepository.findByIdWithFilmes(diretor1.getId());
			System.out.println("\nDIRETOR COM ID " + diretor1.getId() + " E SEUS FILMES:");
			System.out.println("DIRETOR: " + diretor.getNome());
			diretor.getFilmes().forEach(filme -> System.out.println("FILMES: " + filme.getTitulo()));
		};
	}

	// @Bean
	// public CommandLineRunner initDiretor(@Autowired DiretorRepository diretorRepository) {
	// 	return args -> {
	// 		System.out.println("**INSERINDO DIRETORES**");

	// 		//diretores
	// 		Diretor diretor1 = new Diretor(null, "Chris Columbus");
	// 		Diretor diretor2 = new Diretor(null, "Peter Jackson");
	// 		Diretor diretor3 = new Diretor(null, "Alfonso Cuarón");

	// 		//salvando os diretores
	// 		diretor1 = diretorRepository.save(diretor1);
	// 		diretor2 = diretorRepository.save(diretor2);
	// 		diretor3 = diretorRepository.save(diretor3);

	// 		//diretor com nome comecando com chris
	// 		List<Diretor> diretores = diretorRepository.findByNomeStartingWith("Chris");
	// 		System.out.println("Diretores com nome começando com 'Chris':");
	// 		diretores.forEach(diretor -> System.out.println(diretor.getNome()));

	// 		//diretor com id especifico e filmes associados
	// 		Diretor diretor = diretorRepository.findByIdWithFilmes(diretor1.getId());
	// 		System.out.println("\nDiretor com ID " + diretor1.getId() + " e seus filmes:");
	// 		System.out.println("Diretor: " + diretor.getNome());
	// 		diretor.getFilmes().forEach(filme -> System.out.println("Filme: " + filme.getTitulo()));
	// 	};
	// }

}