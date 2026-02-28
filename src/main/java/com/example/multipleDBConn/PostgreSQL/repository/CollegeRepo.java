package com.example.multipleDBConn.PostgreSQL.repository;

import com.example.multipleDBConn.PostgreSQL.entity.College;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollegeRepo extends JpaRepository<College,Long> {



}
