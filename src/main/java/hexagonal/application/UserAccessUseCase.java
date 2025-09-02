package hexagonal.application;

import hexagonal.domain.User;

public interface UserAccessUseCase {
    String createUser(User user);
    String login(User user);
}
