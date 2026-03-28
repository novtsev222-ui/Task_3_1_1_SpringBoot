package pp_3_1_1_springboot.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pp_3_1_1_springboot.model.User;


@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}
