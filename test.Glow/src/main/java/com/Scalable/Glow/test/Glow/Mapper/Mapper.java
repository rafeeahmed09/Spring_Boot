package com.Scalable.Glow.test.Glow.Mapper;

public interface Mapper<A, B> {

    B mapToDTO(A a);

    A mapToEntity(B b);
}
