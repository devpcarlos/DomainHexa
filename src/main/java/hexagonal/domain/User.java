package hexagonal.domain;

import hexagonal.domain.vo.State;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.util.Optional;


@NoArgsConstructor
@Data
public class User {

    private Long id;
    @NonNull
    private String email;
    @NonNull
    private String password;
    private State state;

    public User(Long id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }

    public void isEmailAlreadyUsed(String email) {
        if (this.email.equals(email)) {
            throw new IllegalArgumentException("Email is already used");
        }
    }

    public String login(Optional<User> email) {
        if (email.isPresent()) {
            var user = email.get();
            var passwordCorrect = isThePasswordCorrect(user);
            if(passwordCorrect) {
                return "Success";
            }else {
                return "Wrong password";
            }
        }else {
            return "User not found";
        }
    }

    private boolean isThePasswordCorrect(User user) {
        return this.password.equals(user.password);
    }


}
