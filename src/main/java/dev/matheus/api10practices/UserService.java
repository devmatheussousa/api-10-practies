package dev.matheus.api10practices;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(UserRequest userRequest) {
        User user = new User();
        user.setName(userRequest.name());
        user.setPassword(userRequest.password());
        return userRepository.save(user);
    }

}
