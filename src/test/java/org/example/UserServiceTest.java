package org.example;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.extension.ExtendWith;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @Test
    void create_shouldSaveUser() {
        User input = new User(null, "Alex", "alex@gmail.com", 30);
        User expected = new User(1L, "Alex", "alex@gmail.com", 30);

        when(userRepository.save(any())).thenReturn(expected);

        User result = userService.create(input);

        assertThat(result.getId()).isEqualTo(1L);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void findById_shouldReturnUser() {
        User user = new User(1L, "Kate", "kate@ya.ru", 25);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.findById(1L);

        assertThat(result.getName()).isEqualTo("Kate");
        verify(userRepository).findById(1L);
    }
}