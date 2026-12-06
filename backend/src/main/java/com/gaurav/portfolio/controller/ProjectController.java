package com.gaurav.portfolio.controller;
import com.gaurav.portfolio.model.Project;import com.gaurav.portfolio.repo.ProjectRepository;
import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/projects")
public class ProjectController {
 private final ProjectRepository repo;public ProjectController(ProjectRepository r){repo=r;}
 @GetMapping public List<Project> all(@RequestParam(required=false) String search,@RequestParam(required=false) String category){
  if(category!=null&&!category.isBlank())return repo.findByCategoryIgnoreCase(category);
  if(search!=null&&!search.isBlank())return repo.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(search,search);
  return repo.findAll();
 }
 @GetMapping("/{id}") public Project one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
}
