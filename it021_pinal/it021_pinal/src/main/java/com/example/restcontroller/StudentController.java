package com.example.restcontroller;

import com.example.entity.Student;
import com.example.exception.StudentNotFoundException;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {


    private List<Student> allStudents;

    @PostConstruct
    public void loadStudents() {

        allStudents = new ArrayList<>();

        allStudents.add(new Student(1, "Tom", "tom@gmail.com", 6, "Ahmedabad", "Male", "B.Tech-IT"));
        allStudents.add(new Student(2, "Will", "will@gmail.com", 6, "Vadodara", "Male", "B.Tech-IT"));
        allStudents.add(new Student(3, "Jenifer", "jenifer@gmail.com", 6, "Vadodara", "Female", "B.Tech-IT"));
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return allStudents;
    }

    @GetMapping("/students/{studentId}")
    public Student getStudentById(@PathVariable int studentId) {

        Student matchingStudent =
                allStudents.stream()
                        .filter(student -> student.getId() == studentId)
                        .findFirst()
                        .orElse(null);
        if(matchingStudent==null)
            throw new StudentNotFoundException("Student not found with id "+studentId);

        return matchingStudent;
    }

    @PostMapping("/students")
    public Student addNewStudent(@RequestBody Student student) {

        if (student.getId() == 0) {
            student.setId(allStudents.size() + 1);
        }

        allStudents.add(student);
        return student;
    }
    @PatchMapping("/students/{studentId}")
    public Student updateStudent(@RequestBody Student updatedStudent,
                                 @PathVariable int studentId) {

        Student matchingStudent =
                allStudents.stream()
                        .filter(student -> student.getId() == studentId)
                        .findFirst()
                        .orElse(null);

        if (matchingStudent != null) {

            if (updatedStudent.getName() != null)
                matchingStudent.setName(updatedStudent.getName());

            if (updatedStudent.getCity() != null)
                matchingStudent.setCity(updatedStudent.getCity());

            if (updatedStudent.getEmail() != null)
                matchingStudent.setEmail(updatedStudent.getEmail());

            if (updatedStudent.getGender() != null)
                matchingStudent.setGender(updatedStudent.getGender());

            if (updatedStudent.getSemester() != 0)
                matchingStudent.setSemester(updatedStudent.getSemester());

            if (updatedStudent.getProgram() != null)
                matchingStudent.setProgram(updatedStudent.getProgram());
        }

        return matchingStudent;
    }
    @DeleteMapping("/students/{studentId}")
    public String deleteStudentById(@PathVariable int studentId) {

        Student matchingStudent =
                allStudents.stream()
                        .filter(student -> student.getId() == studentId)
                        .findFirst()
                        .orElse(null);

        if (matchingStudent != null) {
            allStudents.remove(matchingStudent);
            return "Student with id=" + studentId + " removed successfully";
        }

        return "Student not found";
    }

}