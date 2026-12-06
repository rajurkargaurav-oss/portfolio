package com.gaurav.portfolio.controller;
import com.gaurav.portfolio.model.Project;import com.gaurav.portfolio.repo.*;
import org.springframework.beans.factory.annotation.Value;import org.springframework.web.bind.annotation.*;import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;import java.util.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final ProjectRepository projects;private final ContactRepository contacts;private final UserRepository users;private final Path uploadDir;
 public AdminController(ProjectRepository p,ContactRepository c,UserRepository u,@Value("${app.uploads-dir}") String dir){projects=p;contacts=c;users=u;uploadDir=Path.of(dir).toAbsolutePath();}
 @PostMapping("/projects") public Project create(@RequestParam String title,@RequestParam String description,@RequestParam String category,@RequestParam(required=false) MultipartFile image)throws Exception{
  String url=image==null?null:store(image);return projects.save(new Project(title,description,category,url));
 }
 @PutMapping("/projects/{id}") public Project update(@PathVariable Long id,@RequestBody Project input){Project p=projects.findById(id).orElseThrow();p.title=input.title;p.description=input.description;p.category=input.category;p.projectUrl=input.projectUrl;return projects.save(p);}
 @DeleteMapping("/projects/{id}") public void delete(@PathVariable Long id){projects.deleteById(id);}
 @PostMapping("/uploads") public Map<String,String> upload(@RequestParam MultipartFile file)throws Exception{return Map.of("url",store(file));}
 private String store(MultipartFile f)throws Exception{
  if(f.isEmpty()||f.getSize()>10*1024*1024)throw new IllegalArgumentException("File must be non-empty and <= 10MB");
  String type=Objects.toString(f.getContentType(),"");if(!type.startsWith("image/")&&!type.equals("application/pdf"))throw new IllegalArgumentException("Only images and PDF files are allowed");
  Files.createDirectories(uploadDir);String name=UUID.randomUUID()+"-"+Path.of(Objects.requireNonNull(f.getOriginalFilename())).getFileName();Files.copy(f.getInputStream(),uploadDir.resolve(name),StandardCopyOption.REPLACE_EXISTING);return "/uploads/"+name;
 }
 @GetMapping("/analytics") public Map<String,Long> analytics(){return Map.of("projects",projects.count(),"messages",contacts.count(),"users",users.count());}
}
