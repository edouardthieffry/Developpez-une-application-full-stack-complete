package com.openclassrooms.mddapi.services;

import com.openclassrooms.mddapi.models.User;
import com.openclassrooms.mddapi.repository.UserRepository;
import com.openclassrooms.mddapi.services.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.util.AssertionErrors.assertEquals;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
  @Mock
  private UserRepository userRepository;

  @InjectMocks
  private UserService userService;

  @Test
  void shouldCreateUserSuccessfully(){
    User user = new User();
    user.setEmail("john@mdd.com");
    user.setUsername("John Smith");
    user.setPassword("test!password");

    when(userRepository.findById(1)).thenReturn(Optional.of(user));

    User result = userService.getUserById(1);

    Assertions.assertNotNull(result);
    assertEquals("except to be John", result.getUsername(), user.getUsername());
    assertEquals("john@mdd.com", result.getEmail(),user.getEmail());

    verify(userRepository).findById(1);

  }

  @Test
  void shouldThrowExceptionWhenUserNotFound() {

    when(userRepository.findById(1)).thenReturn(Optional.empty());

    Assertions.assertThrows(RuntimeException.class, () -> {
      userService.getUserById(1);
    });
  }

}
