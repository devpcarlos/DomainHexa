package hexagonal.application.OutPort;

import hexagonal.domain.User;

import java.util.Optional;

public interface UserOutPort {
    Optional<User> findByEmail(String email);
    void saveUser(User user) throws Exception;
}
