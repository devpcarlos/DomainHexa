package hexagonal.application.InPort;

import hexagonal.application.OutPort.UserOutPort;
import hexagonal.application.UserAccessUseCase;
import hexagonal.domain.User;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UserInPort implements UserAccessUseCase {

   UserOutPort userOutPort;

    @Override
    public String createUser(User user) throws Exception {
        user.isEmailAlreadyUsed(
                userOutPort
                    .findByEmail(user.getEmail()));
                userOutPort.saveUser(user);
        return "User created";
    }

    @Override
    public String login(User user) {
        return user.login(
                userOutPort.findByEmail(user.getEmail()));
    }
}
