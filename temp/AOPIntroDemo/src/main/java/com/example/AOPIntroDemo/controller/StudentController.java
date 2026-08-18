package controller;

import com.example.AOPIntroDemo.entity.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.MethodLoggingDecorator;
import service.StudentServiceImplementation;
import service.StudentServiceInterface;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    StudentServiceInterface studentService;
    public StudentController(StudentServiceImplementation studentService)
    {
        this.studentService = studentService;
    }
    @PostMapping
    public ResponseEntity<String> createStduent(Student student)
    {
        studentService.createStudent(student);
        return ResponseEntity.ok("Created");
    }
}
