package com.Scalable.Glow.test.Glow.Services;

import com.Scalable.Glow.test.Glow.Entity.Signup_Entity;
import com.Scalable.Glow.test.Glow.Repository.SignupRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class SignupServiceImpl implements Signup_Service {


    private final SignupRepository signupRepository;

    public SignupServiceImpl(SignupRepository signupRepository) {
        this.signupRepository = signupRepository;
    }

    @Override
    public Signup_Entity createSignup(Signup_Entity signupEntity) {
        return signupRepository.save(signupEntity);
    }

    @Override
    public Optional<Signup_Entity> getSignup(long id) {
        return signupRepository.findById(id);
    }

    @Override
    public List<Signup_Entity> findAll() {
        return StreamSupport.stream(signupRepository.findAll().spliterator(), false)
                .collect(Collectors.toList());
    }

    @Override
    public boolean exists(Long id) {
        return signupRepository.existsById(id);
    }

    @Override
    public Signup_Entity updateSignup(Long id, Signup_Entity signupEntity) {
        signupEntity.setId(id);
        return signupRepository.save(signupEntity);
    }

    @Override
    public Signup_Entity  partailUpdate(long id, Signup_Entity signupEntity) {
        return signupRepository.findById(id)
                .map(existingSignup -> {
                    Optional.ofNullable(signupEntity.getName()).ifPresent(existingSignup::setName);
                    return signupRepository.save(existingSignup);
                })

                .orElseThrow(() -> new RuntimeException("Signup not found with id: " + id));
    }

    @Override
    public void delete(long id) {
        signupRepository.deleteById(id);
    }
}
