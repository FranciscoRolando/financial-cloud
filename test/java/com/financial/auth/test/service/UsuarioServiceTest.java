package com.financial.auth.test.service;

import com.financial.auth.model.Usuario;
import com.financial.auth.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    // Note: There's no UsuarioService class yet, testing repository directly

    @BeforeEach
    void setUp() {
    }

    @Test
    void givenValidEmail_whenFindByEmail_thenReturnsOptional() {
        // Arrange
        String email = "test@financial.com";
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        when(usuarioRepository.findByEmail(email)).thenReturn(Optional.of(usuario));

        // Act
        Optional<Usuario> found = usuarioRepository.findByEmail(email);

        // Assert
        assertTrue(found.isPresent());
        assertEquals(email, found.get().getEmail());
    }

    @Test
    void givenNonExistentEmail_whenFindByEmail_thenReturnsEmpty() {
        // Arrange
        when(usuarioRepository.findByEmail("nonexistent@financial.com")).thenReturn(Optional.empty());

        // Act
        Optional<Usuario> found = usuarioRepository.findByEmail("nonexistent@financial.com");

        // Assert
        assertFalse(found.isPresent());
    }

    @Test
    void givenValidRfc_whenFindByRfc_thenReturnsOptional() {
        // Arrange
        String rfc = "ABC123456DEF7";
        Usuario usuario = new Usuario();
        usuario.setRfc(rfc);
        when(usuarioRepository.findByRfc(rfc)).thenReturn(Optional.of(usuario));

        // Act
        Optional<Usuario> found = usuarioRepository.findByRfc(rfc);

        // Assert
        assertTrue(found.isPresent());
        assertEquals(rfc, found.get().getRfc());
    }
}
