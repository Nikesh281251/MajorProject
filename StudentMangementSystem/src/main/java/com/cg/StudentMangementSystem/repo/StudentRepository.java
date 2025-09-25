package com.cg.StudentMangementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.StudentMangementSystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long>{

}
