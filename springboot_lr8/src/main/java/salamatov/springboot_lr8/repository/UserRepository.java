package salamatov.springboot_lr8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import salamatov.springboot_lr8.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
