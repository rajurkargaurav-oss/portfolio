package com.gaurav.portfolio.config;
import com.gaurav.portfolio.model.AppUser;import com.gaurav.portfolio.repo.UserRepository;
import org.springframework.beans.factory.annotation.Value;import org.springframework.boot.CommandLineRunner;import org.springframework.context.annotation.Bean;import org.springframework.context.annotation.Configuration;import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration public class BootstrapAdmin {
 @Bean CommandLineRunner seedAdmin(UserRepository users,PasswordEncoder encoder,@Value("${ADMIN_EMAIL:}") String email,@Value("${ADMIN_PASSWORD:}") String password){
  return args->{if(!email.isBlank()&&!password.isBlank()&&!users.existsByEmail(email.toLowerCase()))users.save(new AppUser("Portfolio Admin",email.toLowerCase(),encoder.encode(password),"ADMIN"));};
 }
}
