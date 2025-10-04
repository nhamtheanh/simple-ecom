package com.nhamtheanh.ecom_project.repository;

import com.nhamtheanh.ecom_project.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<Users,Integer> {

    Users findByUsername(String username);

}
