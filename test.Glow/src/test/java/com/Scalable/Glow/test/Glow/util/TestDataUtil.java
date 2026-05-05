package com.Scalable.Glow.test.Glow.util;

import com.Scalable.Glow.test.Glow.DTO.Signup_DTO;
import com.Scalable.Glow.test.Glow.Entity.Signup_Entity;



public class TestDataUtil {

    public TestDataUtil() {
    }

    public static Signup_Entity createSignupEntityA() {
        Signup_Entity signup = new Signup_Entity();
        signup.setId(1L);
        signup.setName("jho Dpb");
        signup.setPhone(9200145720L);
        signup.setEmail("test@gmail.com");
        signup.setMessage("Hello from test");
        return signup;
    }


    public static Signup_Entity createSignupEntityB(){
        Signup_Entity signup = new Signup_Entity();
        signup.setId(2L);
        signup.setName("Dob");
        signup.setPhone(2345678901L);
        signup.setEmail("Teat2@gmail.com");
        signup.setMessage("Hi");
        return signup;
    }

    public static Signup_DTO createSignupDTOC(){
        Signup_DTO signup = new Signup_DTO();
        signup.setId(3L);
        signup.setName("sam");
        signup.setPhone(234098761L);
        signup.setEmail("Test2@gmail.com");
        signup.setMessage("Help");
        return signup;
    }

    public static Signup_DTO createSignupDtoC() {
        Signup_DTO signup = new Signup_DTO();
        signup.setId(3L);
        signup.setName("sam");
        signup.setPhone(234098761L);
        signup.setEmail("Test2@gmail.com");
        signup.setMessage("Help");
        return signup;
    }
}
