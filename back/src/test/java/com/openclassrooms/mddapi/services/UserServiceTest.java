package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;
@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
  @Mock
  private UserRepository userRepository;

  @InjectMocks
  private UserService userService;

  @Test
  void shouldResolveAuthenticatedUserByJwtSubjectEmail() {
    User user = new User();
    user.setEmail("john@mdd.com");
    user.setUsername("John Smith");
    SecurityContextHolder.getContext().setAuthentication(
            new UsernamePasswordAuthenticationToken("john@mdd.com", null));
    when(userRepository.findByEmail("john@mdd.com")).thenReturn(Optional.of(user));

    try {
      var result = userService.getCurrentUser();

      Assertions.assertEquals("john@mdd.com", result.getEmail());
      Assertions.assertEquals("John Smith", result.getUsername());
      verify(userRepository).findByEmail("john@mdd.com");
    } finally {
      SecurityContextHolder.clearContext();
    }
  }

  @Test
  void shouldReturnUserWhenIdExists(){
    User user = new User();
    user.setEmail("john@mdd.com");
    user.setUsername("John Smith");
    user.setPassword("test!password");

    when(userRepository.findById(1L)).thenReturn(Optional.of(user));

    User result = userService.getUserById(1L);

    Assertions.assertNotNull(result);
    Assertions.assertEquals("John Smith", result.getUsername(), user.getUsername());
    Assertions.assertEquals("john@mdd.com", result.getEmail(),user.getEmail());

    verify(userRepository).findById(1L);

  }
  @Test
  void shouldThrowExceptionWhenUserNotFound() {

    when(userRepository.findById(1L)).thenReturn(Optional.empty());

    Assertions.assertThrows(RuntimeException.class, () -> {
      userService.getUserById(1L);
    });
  }

  @Test
  void shouldCreateUserSuccessfully() {

    User user = new User();
    user.setEmail("john@mdd.com");
    user.setUsername("John Smith");
    user.setPassword("test!password");

    when(userRepository.save(user)).thenReturn(user);

    User result = userService.createUser(user);

    Assertions.assertNotNull(result);
    Assertions.assertEquals("John Smith", result.getUsername());

    verify(userRepository, times(1)).save(user);
  }
  @Test
  void shouldReturnUserWhenEmailExists() {

    User user = new User();
    user.setEmail("john@mdd.com");
    user.setUsername("John Smith");
    user.setPassword("test!password");

    when(userRepository.findByEmail("john@gmail.com"))
            .thenReturn(Optional.of(user));

    User result = userService.getUserByEmail("john@gmail.com");

    Assertions.assertEquals("John Smith", result.getUsername());
    Assertions.assertSame(result,user);
  }

  @Test
  void shouldThrowExceptionWhenEmailDoesNotExist() {

    when(userRepository.findByEmail("unknown@gmail.com"))
            .thenReturn(Optional.empty());

    Assertions.assertThrows(RuntimeException.class, () -> {
      userService.getUserByEmail("unknown@gmail.com");
    });
  }

  @Test
  void shouldDeleteUserSuccessfully() {

    when(userRepository.existsById(1L)).thenReturn(true);

    userService.deleteUser(1L);

    verify(userRepository, times(1)).deleteById(1L);
  }
}
