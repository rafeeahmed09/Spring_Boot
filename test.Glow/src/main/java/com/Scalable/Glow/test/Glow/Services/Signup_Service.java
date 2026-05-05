package com.Scalable.Glow.test.Glow.Services;

import com.Scalable.Glow.test.Glow.DTO.Signup_DTO;
import com.Scalable.Glow.test.Glow.Entity.Signup_Entity;

import java.util.List;
import java.util.Optional;

public interface Signup_Service {

    Signup_Entity createSignup(Signup_Entity signupEntity);

    Optional<Signup_Entity> getSignup(long id);

    List<Signup_Entity> findAll();

    boolean exists(Long id);

    Signup_Entity updateSignup(Long id, Signup_Entity signupEntity);

    Signup_Entity partailUpdate(long id, Signup_Entity signupEntity);

    void delete(long id);
}
