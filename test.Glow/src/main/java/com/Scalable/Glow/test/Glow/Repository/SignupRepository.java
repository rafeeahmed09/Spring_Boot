package com.Scalable.Glow.test.Glow.Repository;


import com.Scalable.Glow.test.Glow.Entity.Signup_Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SignupRepository extends JpaRepository<Signup_Entity, Long> {
}
