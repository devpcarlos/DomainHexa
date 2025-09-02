package hexagonal.domain.specification;

import hexagonal.domain.User;
import hexagonal.domain.vo.State;

public class ActiveUserSpecification implements UserSpecification {
    @Override
    public boolean isSatisfiedBy(User user) {
        return user.getState() == State.ACTIVE;
    }
}
