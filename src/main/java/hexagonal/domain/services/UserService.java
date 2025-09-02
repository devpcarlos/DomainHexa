package hexagonal.domain.services;

import hexagonal.domain.User;
import hexagonal.domain.specification.UserSpecification;

public class UserService {

   public boolean validateUser(User user, UserSpecification userSpecification) {
       return userSpecification.isSatisfiedBy(user);
    }
}
