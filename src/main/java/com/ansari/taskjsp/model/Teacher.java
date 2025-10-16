package com.ansari.taskjsp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {

    @Id
    private Integer id;

    private String name;
    private Integer age;


    @OneToMany(mappedBy = "teacher" , cascade = CascadeType.ALL)
    private List<Student> students;

}
