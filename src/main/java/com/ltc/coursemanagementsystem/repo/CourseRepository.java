package com.ltc.coursemanagementsystem.repo;

import com.ltc.coursemanagementsystem.model.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<CourseEntity,Long> {

}
