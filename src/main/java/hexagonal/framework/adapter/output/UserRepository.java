package hexagonal.framework.adapter.output;

import hexagonal.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public abstract class UserRepository implements JpaRepository<User, Long> {
    public Optional<User> findByEmail(String email) {
        return findByEmail(email).stream().findFirst();
        }
}
