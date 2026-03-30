package com.klef.exp9_exception;

import java.util.*;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")

public class StudentController {

    List<Student> list = new ArrayList<>();

    public StudentController() {
        list.add(new Student(1,"Manogna"));
        list.add(new Student(2,"Ravi"));
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if(id <= 0)
            throw new InvalidInputException("Invalid ID format");

        return list.stream()
                .filter(s -> s.getId()==id)
                .findFirst()
                .orElseThrow(() ->
                    new StudentNotFoundException("Student not found with ID "+id));
    }
}