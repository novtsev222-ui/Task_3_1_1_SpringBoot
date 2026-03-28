package pp_3_1_1_springboot.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pp_3_1_1_springboot.model.User;
import pp_3_1_1_springboot.repositories.UserRepository;


import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    @Transactional
    public void saveUser(User user) {
        userRepository.save(user);
    }


    @Transactional(readOnly = true)
    public User getUser(int id) {
        return userRepository.findById(id).orElse(null);
    }


    @Transactional
    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }
}