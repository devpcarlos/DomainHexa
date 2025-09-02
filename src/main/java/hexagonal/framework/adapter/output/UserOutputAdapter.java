package hexagonal.framework.adapter.output;

import hexagonal.application.OutPort.UserOutPort;
import hexagonal.domain.User;

import java.util.Optional;

public class UserOutputAdapter implements UserOutPort {

    public UserRepository userRepository;

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public void saveUser(User user) throws Exception {
        UserData userData = UserMapper.userDomainToData(user);
        userRepository.save(user);

    }}
