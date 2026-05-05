package com.Scalable.Glow.test.Glow.Controller;

import com.Scalable.Glow.test.Glow.DTO.Signup_DTO;
import com.Scalable.Glow.test.Glow.Entity.Signup_Entity;
import com.Scalable.Glow.test.Glow.Mapper.Mapper;
import com.Scalable.Glow.test.Glow.Services.Signup_Service;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequestMapping(path = "/Signs")
@RestController
public class Sign_up_Controller {

    private final Signup_Service signupService;
    private final Mapper<Signup_Entity, Signup_DTO> signupMapper;

    public Sign_up_Controller(Signup_Service signupService,
                              Mapper<Signup_Entity, Signup_DTO> signupMapper) {
        this.signupService = signupService;
        this.signupMapper = signupMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Signup_DTO> create(@RequestBody Signup_DTO signupDTO) {
        Signup_Entity entity = signupMapper.mapToEntity(signupDTO);
        Signup_Entity saved = signupService.createSignup(entity);
        return new ResponseEntity<>(signupMapper.mapToDTO(saved), HttpStatus.CREATED);
    }

   @GetMapping
   public List<Signup_DTO> listsignup(){
        List<Signup_Entity> signup = signupService.findAll();
        return signup.stream()
                .map(signupMapper::mapToDTO)
                .collect(Collectors.toList())
                .reversed();
   }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Signup_DTO> getSignup(@PathVariable("id") Long id) {
        Optional<Signup_Entity> Signup = signupService.getSignup(id);
         return Signup.map(Signup_Entity ->{
            Signup_DTO signupDto = signupMapper.mapToDTO(Signup_Entity);
            return new ResponseEntity<>(signupDto,HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));

    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<Signup_DTO> fullUpdateSignup(
            @PathVariable("id") Long id,
            @RequestBody Signup_DTO signupDto) {
        if (!signupService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
        signupDto.setId(id);
        Signup_Entity updated = signupService.updateSignup(id, signupMapper.mapToEntity(signupDto));
        return ResponseEntity.ok(signupMapper.mapToDTO(updated));
    }

    @PatchMapping(path = "/Signup/{id}")
    public ResponseEntity<Signup_DTO> partialUpdateSignup(
                         @PathVariable("id") long id,
                         @RequestBody Signup_DTO signupDto
    ){

        if (!signupService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
        Signup_Entity entity = signupMapper.mapToEntity(signupDto);
       Signup_Entity update =  signupService.partailUpdate(id,entity );
       return new ResponseEntity<>(
                    signupMapper.mapToDTO(update),
                    HttpStatus.OK
       );
    }

    @DeleteMapping(path = "/Signup/{id}")
    public ResponseEntity DeleteSignup(@PathVariable("id") long id){
        signupService.delete(id);
        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }
}
