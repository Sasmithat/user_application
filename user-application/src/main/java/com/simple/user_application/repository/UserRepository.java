package com.simple.user_application.repository;
import com.simple.user_application.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User,Long>{

}