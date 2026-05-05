package com.Scalable.Glow.test.Glow.Mapper.imps;

import com.Scalable.Glow.test.Glow.Entity.Logins_Entity;
import com.Scalable.Glow.test.Glow.Mapper.Mapper;
import org.springframework.stereotype.Component;

@Component
public class LoginMapper implements Mapper<Logins_Entity,Logins_Entity> {

    @Override
    public Logins_Entity mapToDTO(Logins_Entity loginsEntity) {
        return loginsEntity;
    }

    @Override
    public Logins_Entity mapToEntity(Logins_Entity loginsEntity) {
        return loginsEntity;
    }
}
