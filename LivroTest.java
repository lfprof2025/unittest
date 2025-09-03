package com.exemplo.biblioteca;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LivroTest {

    @Test
    void deveCriarLivroComTituloEAutor() {
        Livro livro = new Livro("1984", "George Orwell");

        assertEquals("1984", livro.getTitulo());
        assertEquals("George Orwell", livro.getAutor());
        assertFalse(livro.isEmprestado());
    }

    @Test
    void deveEmprestarLivro() {
        Livro livro = new Livro("Dom Quixote", "Cervantes");
        livro.emprestar();

        assertTrue(livro.isEmprestado());
    }

    @Test
    void naoDeveEmprestarLivroJaEmprestado() {
        Livro livro = new Livro("O Hobbit", "Tolkien");
        livro.emprestar();

        assertThrows(IllegalStateException.class, livro::emprestar);
    }

    @Test
    void deveDevolverLivro() {
        Livro livro = new Livro("O Hobbit", "Tolkien");
        livro.emprestar();
        livro.devolver();

        assertFalse(livro.isEmprestado());
    }

    @Test
    void naoDeveDevolverLivroNaoEmprestado() {
        Livro livro = new Livro("Clean Code", "Robert Martin");

        assertThrows(IllegalStateException.class, livro::devolver);
    }
}
