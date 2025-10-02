package com.atividade.spring.service;

import com.atividade.spring.controller.DTOs.CreateLivrosDTO;
import com.atividade.spring.model.Livros;
import com.atividade.spring.repository.LivrosRepository;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class LivrosService {

    private LivrosRepository livrosRepository;

    public LivrosService(LivrosRepository livrosRepository) {
        this.livrosRepository = livrosRepository;
    }

    public Livros createLivro(CreateLivrosDTO createLivrosDTO) {
        var entity = new Livros(
                createLivrosDTO.titulo(),
                createLivrosDTO.autor(),
                createLivrosDTO.codigoIsbn(),
                createLivrosDTO.preco(),
                createLivrosDTO.anoPublicacao()
        );

        Livros livros = livrosRepository.save(entity);
        return livros;
    }

    public List<Livros> listLivros() {return livrosRepository.findAll();}

    public Optional<Livros> getLivroById(String id) {
        return livrosRepository.findById(Integer.parseInt(id));
    }

    public void updateUser(String id, CreateLivrosDTO createLivrosDTO) {
        int livroId = Integer.parseInt(id);

        var livroEntity = livrosRepository.findById(livroId);

        if(livroEntity.isPresent()) {
            Livros livro = livroEntity.get();
            if(createLivrosDTO.titulo() != null) {
                livro.setTitulo(createLivrosDTO.titulo());
            }

            if(createLivrosDTO.autor() != null) {
                livro.setAutor(createLivrosDTO.autor());
            }

            if(createLivrosDTO.codigoIsbn() != null) {
                livro.setCodigoIsbn(createLivrosDTO.codigoIsbn());
            }

            if(createLivrosDTO.preco() != null) {
                livro.setPreco(createLivrosDTO.preco());
            }

            if(createLivrosDTO.anoPublicacao() != null) {
                livro.setAnoPublicacao(createLivrosDTO.anoPublicacao());
            }

            livrosRepository.save(livro);
        }

    }

    public void deleteUser(String id) {
        int livroId = Integer.parseInt(id);

        Boolean livroExist = livrosRepository.existsById(livroId);

        if(livroExist) {
            livrosRepository.deleteById(livroId);
        }
    }

}
