package hexagonal.framework.adapter.Input;

import hexagonal.application.UserAccessUseCase;
import hexagonal.domain.User;

public class UserInputAdapater {

    UserAccessUseCase userAccessUseCase;

    public String createUser(User user) {
        return userAccessUseCase.createUser(user);
    }

    public String login(User user) {
        return userAccessUseCase.login(user);
    }
}
