package com.example.multipleDBConn.Mysql.repository;

import com.example.multipleDBConn.Mysql.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {


}
