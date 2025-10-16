package com.ansari.taskjsp.repo;

import com.ansari.taskjsp.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepo extends JpaRepository<Teacher, Integer> {
}
