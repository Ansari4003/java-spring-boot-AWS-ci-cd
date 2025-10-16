package com.ansari.taskjsp.repo;

import com.ansari.taskjsp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student, Integer> {

    @Query("FROM Student e WHERE e.age < 21")
    List<Student> findEmployeesWithAgeLessThan21();

    @Query("FROM Student e WHERE e.age > 21")
    List<Student> findEmployeesWithAgeGreaterThan21();

    @Query("FROM Student e WHERE LOWER(e.name) LIKE '%a'")
    List<Student> findEmployeesWithNameEndingWithA();

    @Query("FROM Student e WHERE LOWER(e.name) LIKE 'a%'")
    List<Student> findEmployeesWithNameStartingWithA();

    @Query("FROM Student e WHERE e.id = 1")
    Student findEmployeeWithIdOne();

    @Query("FROM Student e WHERE e.age = 21")
    List<Student> findEmployeesWithExactAge21();


}
