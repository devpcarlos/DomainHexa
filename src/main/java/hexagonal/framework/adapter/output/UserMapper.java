package hexagonal.framework.adapter.output;

import hexagonal.domain.User;

import java.util.Optional;

public class UserMapper {

    public static Optional<User> userDataToDomain(Optional<UserData> optionalUserData) {
        if (optionalUserData.isPresent()) {
            UserData userData = optionalUserData.get();
            return Optional.of(new User(
                    userData.getId(),
                    userData.getEmail(),
                    userData.getPassword()
            ));
        }
        return Optional.empty();
    }

    public static UserData userDomainToData(User user) {
        UserData userData = new UserData();
        userData.setId(user.getId());
        userData.setEmail(user.getEmail());
        userData.setPassword(user.getPassword());
        return userData;
    }
}
