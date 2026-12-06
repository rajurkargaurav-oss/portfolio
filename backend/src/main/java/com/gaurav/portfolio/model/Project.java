package com.gaurav.portfolio.model;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class Project {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String title;
 @Column(length=4000) public String description;
 public String category;
 public String imageUrl;
 public String projectUrl;
 public Instant createdAt=Instant.now();
 protected Project(){}
 public Project(String title,String description,String category,String imageUrl){this.title=title;this.description=description;this.category=category;this.imageUrl=imageUrl;}
}
