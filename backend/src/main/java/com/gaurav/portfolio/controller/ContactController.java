package com.gaurav.portfolio.controller;
import com.gaurav.portfolio.model.ContactMessage;import com.gaurav.portfolio.repo.ContactRepository;
import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/contact")
public class ContactController {
 private final ContactRepository repo;public ContactController(ContactRepository r){repo=r;}
 public record ContactRequest(String name,String email,String message){}
 @PostMapping public Map<String,String> send(@RequestBody ContactRequest r){if(r.name()==null||r.email()==null||r.message()==null)throw new IllegalArgumentException("All fields are required");repo.save(new ContactMessage(r.name(),r.email(),r.message()));return Map.of("message","Thank you. Your message has been received.");}
}
