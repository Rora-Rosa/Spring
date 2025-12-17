package com.amor.esperanza;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/AllStudentInformation")
public class KnustStudentController {


    // In memory list
    private List<KnustStudent> students = new ArrayList<>(
         List.of(
                new KnustStudent(
                         "Ella",
                        20806612,
                        "Computer Science"
                ),
                new KnustStudent(
                        "Jenifer",
                        20806614,
                        "Food Science"
                ),
                new KnustStudent(
                        "Mumin",
                        20806615,
                        "Pharmacy"
                ),
                new KnustStudent(
                        "Frank",
                        20806616,
                        "Mathematics"
                )
        )
    );

    @GetMapping()
    public List<KnustStudent> getAllStudents() {
        return students;
    }

    //Get a single student by id
    @GetMapping("/{id}")
    public KnustStudent getStudentById(@PathVariable Integer id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // add a student
    @PostMapping
    public KnustStudent addStudent(@RequestBody KnustStudent student) {
        students.add(student);
        return student;
    }

    //delete a student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Integer id) {
        students.removeIf(student -> student.getId().equals(id));
    }





    }





