package salamatov.springboot_lr8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import salamatov.springboot_lr8.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Role findByName(String name);
}
