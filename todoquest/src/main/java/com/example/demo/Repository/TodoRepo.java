package com.example.demo.Repository;

import com.example.demo.Entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TodoRepo extends JpaRepository<Todo, Long> {
    List<Todo> findByUserUsername(String username);
}
