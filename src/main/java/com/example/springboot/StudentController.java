package com.example.springboot;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private ArrayList<String> students = new ArrayList<>();

    @GetMapping("/home")
    public String home() {
        return "Welcome to Spring Boot";
    }

    // Get all students
    @GetMapping("/getstudents")
    public ArrayList<String> getAllStudents() {
        return students;
    }

    // Get one student by id
    @GetMapping("/getstudents/{id}")
    public String getStudent(@PathVariable int id) {

        if (id >= students.size() || id < 0) {
            return "Invalid id";
        }

        return students.get(id);
    }

    // Add student
    @PostMapping("/addstudents")
    public String addStudents() {
        students.add("Alice");
        students.add("Siddhanth");
        students.add("vignesh");
        students.add("yogesh");
        students.add("anirudh");
        return "Student added successfully";
    }

    // Update student
    @PutMapping("/updatestudents/{id}")
    public String updateStudents(@PathVariable int id) {

        if (id >= students.size() || id < 0) {
            return "Invalid id";
        }

        students.set(id, "Bob");
        return "Student updated successfully";
    }

    // Delete student
    @DeleteMapping("/deletestudents/{id}")
    public String deleteStudents(@PathVariable int id) {

        if (id >= students.size() || id < 0) {
            return "Invalid id";
        }

        students.remove(id);
        return "Student deleted successfully";
    }
}
/*✅ Best Testing Order
Add student
curl -X POST http://localhost:8080/addstudents
View all
curl http://localhost:8080/getstudents
View one
curl http://localhost:8080/getstudents/0
Update
curl -X PUT http://localhost:8080/updatestudents/0
Delete
curl -X DELETE http://localhost:8080/deletestudents/0 */