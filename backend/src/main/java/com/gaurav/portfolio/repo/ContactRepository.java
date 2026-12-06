package com.gaurav.portfolio.repo;
import com.gaurav.portfolio.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ContactRepository extends JpaRepository<ContactMessage,Long>{}
