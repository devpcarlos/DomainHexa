package hexagonal.domain.specification;

import hexagonal.domain.User;

public interface UserSpecification {
    boolean isSatisfiedBy(User user);
}
