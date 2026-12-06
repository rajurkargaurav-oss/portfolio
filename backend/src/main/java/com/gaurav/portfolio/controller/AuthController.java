package com.gaurav.portfolio.controller;
import com.gaurav.portfolio.model.AppUser;import com.gaurav.portfolio.repo.UserRepository;import com.gaurav.portfolio.security.JwtService;
import jakarta.validation.constraints.*;import org.springframework.http.*;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 public record RegisterRequest(@NotBlank String name,@Email String email,@Size(min=8) String password){}
 public record LoginRequest(@Email String email,@NotBlank String password){}
 @PostMapping("/register") public ResponseEntity<?> register(@RequestBody RegisterRequest r){
  if(users.existsByEmail(r.email()))return ResponseEntity.badRequest().body(Map.of("error","Email already registered"));
  AppUser u=users.save(new AppUser(r.name(),r.email().toLowerCase(),encoder.encode(r.password()),"USER"));
  return ResponseEntity.ok(Map.of("token",jwt.generate(u.email,u.role),"name",u.name,"role",u.role));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@RequestBody LoginRequest r){
  var u=users.findByEmail(r.email().toLowerCase()).orElse(null);
  if(u==null||!encoder.matches(r.password(),u.passwordHash))return ResponseEntity.status(401).body(Map.of("error","Invalid email or password"));
  return ResponseEntity.ok(Map.of("token",jwt.generate(u.email,u.role),"name",u.name,"role",u.role));
 }
}
