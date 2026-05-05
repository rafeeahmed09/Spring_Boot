package com.Scalable.Glow.test.Glow.Mapper.imps;

import com.Scalable.Glow.test.Glow.DTO.Signup_DTO;
import com.Scalable.Glow.test.Glow.Entity.Signup_Entity;
import com.Scalable.Glow.test.Glow.Mapper.Mapper;
import org.springframework.stereotype.Component;

@Component
public class SignupMapplethorpe implements Mapper<Signup_Entity, Signup_DTO> {

    @Override
    public Signup_DTO mapToDTO(Signup_Entity signup) {
        if (signup == null) {
            return null;
        }

        Signup_DTO dto = new Signup_DTO();
        dto.setId(signup.getId());
        dto.setName(signup.getName());
        dto.setEmail(signup.getEmail());
        dto.setPhone(signup.getPhone());
        dto.setMessage(signup.getMessage());
        return dto;
    }

    @Override
    public Signup_Entity mapToEntity(Signup_DTO dto) {
        if (dto == null) {
            return null;
        }

        Signup_Entity entity = new Signup_Entity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setPhone(dto.getPhone());
        entity.setEmail(dto.getEmail());
        entity.setMessage(dto.getMessage());
        return entity;
    }
}
