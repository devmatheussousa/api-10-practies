package dev.matheus.api10practices;


import org.springframework.data.domain.ManagedTypes;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

     List<User> findByNameContaining(String name, Pageable page);
}
