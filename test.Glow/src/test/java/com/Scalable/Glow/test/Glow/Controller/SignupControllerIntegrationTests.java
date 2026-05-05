package com.Scalable.Glow.test.Glow.Controller;

import com.Scalable.Glow.test.Glow.DTO.Signup_DTO;
import com.Scalable.Glow.test.Glow.Entity.Signup_Entity;
import com.Scalable.Glow.test.Glow.Repository.SignupRepository;
import com.Scalable.Glow.test.Glow.Services.SignupServiceImpl;
import com.Scalable.Glow.test.Glow.util.TestDataUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import tools.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class SignupControllerIntegrationTests {

    private MockMvc mockMvc;

    @Autowired
    private SignupServiceImpl signupService;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private SignupRepository signupRepository;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }
 // Post
    @Test
    void createSignupReturnsCreatedEntity() throws Exception {
        Signup_Entity testSignup = TestDataUtil.createSignupEntityA();
        testSignup.setId(null);

        mockMvc.perform(post("/Signs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testSignup)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("jho Dpb"))
                .andExpect(jsonPath("$.email").value("test@gmail.com"))
                .andExpect(jsonPath("$.message").value("Hello from test"));
    }

    @Test
    void listSignupReturnsSavedRecords() throws Exception {
        Signup_Entity signup = TestDataUtil.createSignupEntityA();
        signup.setId(null);
        Signup_Entity saved = signupRepository.save(signup);

        mockMvc.perform(get("/Signs").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(saved.getId()))
                .andExpect(jsonPath("$[0].name").value("jho Dpb"))
                .andExpect(jsonPath("$[0].email").value("test@gmail.com"))
                .andExpect(jsonPath("$[0].message").value("Hello from test"));
    }
// Get
    @Test
    void getSignupReturnsNotFoundWhenMissing() throws Exception {
        mockMvc.perform(get("/Signs/9999").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }


    // PUT Update


    @Test
    void fullUpdateSignupReturns404WhenIdDoesNotExist() throws Exception {
        Signup_DTO testSign = TestDataUtil.createSignupDtoC();

        mockMvc.perform(MockMvcRequestBuilders.put("/Signs/{id}", 9999)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testSign)))
                .andExpect(status().isNotFound());
    }
    
    @Test
    void fullUpdateSignupReturns200UpdatedEntity() throws Exception {

        Signup_Entity testSignup = TestDataUtil.createSignupEntityA();
        testSignup.setId(null);
        Signup_Entity savedSignup = signupRepository.save(testSignup);

        Signup_DTO testSignupDTO = TestDataUtil.createSignupDtoC();
        String json = objectMapper.writeValueAsString(testSignupDTO);

        mockMvc.perform(
                MockMvcRequestBuilders.put("/Signs/{id}", savedSignup.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
        ).andExpect(status().isOk())
         .andExpect(jsonPath("$.id").value(savedSignup.getId()))
         .andExpect(jsonPath("$.name").value(testSignupDTO.getName()))
         .andExpect(jsonPath("$.email").value(testSignupDTO.getEmail()))
         .andExpect(jsonPath("$.message").value(testSignupDTO.getMessage()));
    }

    @Test
    void testThatFullUpdateUpdateExistingSignup() throws Exception{
        Signup_Entity testSignup = TestDataUtil.createSignupEntityA();
        testSignup.setId(null);
        Signup_Entity savedSignup = signupRepository.save(testSignup);
        Signup_Entity entity = TestDataUtil.createSignupEntityB();
        entity.setId(savedSignup.getId());

        String json = objectMapper.writeValueAsString(entity);

        mockMvc.perform(
                        MockMvcRequestBuilders.put("/Signs/{id}", savedSignup.getId())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json)
                ).andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(entity.getId()))
                .andExpect(jsonPath("$.name").value(entity.getName()))
                .andExpect(jsonPath("$.email").value(entity.getEmail()))
                .andExpect(jsonPath("$.message").value(entity.getMessage()));
    }

    @Test
    void fullPatchSignupReturns404WhenIdDoesNotExist() throws Exception {

        try {
            Signup_Entity testSign = TestDataUtil.createSignupEntityA();
            Signup_Entity savedSignup = signupRepository.save(testSign);

            Signup_DTO test = TestDataUtil.createSignupDTOC();
            test.setName("UPDATE");
            String json = objectMapper.writeValueAsString(test);

            mockMvc.perform(MockMvcRequestBuilders.patch("/Signs/Signup/" + savedSignup.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(json)).andExpect(status().isNotFound());


        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Test
    void fullPatchSignupReturns404UpdateSignup() throws Exception {


        try {
            Signup_Entity testSign = TestDataUtil.createSignupEntityA();
            Signup_Entity savedSignup = signupRepository.save(testSign);


            Signup_DTO test = TestDataUtil.createSignupDTOC();
            test.setName("UPDATE");

            String json = objectMapper.writeValueAsString(test);

            mockMvc.perform(MockMvcRequestBuilders.patch("/Signs/Signup/" + savedSignup.getId())
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(json))
                    .andExpect(status().isOk()) // assuming update returns 200
                    .andExpect(jsonPath("$.id").value(savedSignup.getId()))
                    .andExpect(jsonPath("$.name").value("UPDATE"))
                    .andExpect(jsonPath("$.email").value(test.getEmail()))
                    .andExpect(jsonPath("$.message").value(test.getMessage()));
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Test
    public void testThatDeleteSignupReturnsHttpStatus204ForNonExitingSignup() throws Exception{

        mockMvc.perform(
                MockMvcRequestBuilders.delete("/Signs/Signup/999")
                        .contentType(MediaType.APPLICATION_JSON)

        ).andExpect(MockMvcResultMatchers.status().isNoContent());
    }
    @Test
    public void testThatDeleteSignupReturnsHttpStatus204ForExistingSignup() throws Exception{

        try {
            Signup_Entity test = TestDataUtil.createSignupEntityA();
            Signup_Entity savedSignup = signupRepository.save(test);

            mockMvc.perform(
                    MockMvcRequestBuilders.delete("/Signs" + savedSignup.getId())
                            .contentType(MediaType.APPLICATION_JSON)

            ).andExpect(MockMvcResultMatchers.status().isNoContent());
        }catch (Exception e ){
            e.printStackTrace();
        }
    }

}
