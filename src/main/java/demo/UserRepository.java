package demo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
public interface UserRepository extends JpaRepository<User,Integer> {
	 @Query(value = "SELECT * FROM users WHERE email = :email",nativeQuery = true)
	 Optional<User> findByEmail(String email);
}	