package com.exemplo.biblioteca;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BibliotecaTest {

    @Test
    void deveAdicionarLivroNaBiblioteca() {
        Biblioteca biblioteca = new Biblioteca();
        Livro livro = new Livro("Java Básico", "Autor X");

        biblioteca.adicionarLivro(livro);

        assertEquals(1, biblioteca.quantidadeLivros());
    }

    @Test
    void deveBuscarLivroPorTitulo() {
        Biblioteca biblioteca = new Biblioteca();
        Livro livro = new Livro("Java Avançado", "Autor Y");
        biblioteca.adicionarLivro(livro);

        Livro encontrado = biblioteca.buscarPorTitulo("Java Avançado");

        assertNotNull(encontrado);
        assertEquals("Autor Y", encontrado.getAutor());
    }

    @Test
    void deveRetornarNullQuandoLivroNaoExiste() {
        Biblioteca biblioteca = new Biblioteca();

        Livro encontrado = biblioteca.buscarPorTitulo("Não Existe");

        assertNull(encontrado);
    }
}
