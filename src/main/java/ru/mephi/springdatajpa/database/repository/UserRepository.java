package ru.mephi.springdatajpa.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.mephi.springdatajpa.database.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
