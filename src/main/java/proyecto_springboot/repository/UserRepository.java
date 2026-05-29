package proyecto_springboot.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import proyecto_springboot.model.User;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByEmail(String email);
}
