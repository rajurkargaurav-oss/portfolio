package com.gaurav.portfolio.repo;
import com.gaurav.portfolio.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ProjectRepository extends JpaRepository<Project,Long>{
 List<Project> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title,String description);
 List<Project> findByCategoryIgnoreCase(String category);
}
