package com.example.user.service.UserService.repository;

import com.example.user.service.UserService.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepoistory extends JpaRepository<User, Long>{

}
