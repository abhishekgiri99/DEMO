package service;

import com.example.AOPIntroDemo.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class TimeLoggingDecorator implements StudentServiceInterface{
    StudentServiceImplementation studentServiceImplementation;
    public TimeLoggingDecorator(StudentServiceImplementation studentServiceImplementation)
    {
        this.studentServiceImplementation = studentServiceImplementation;
    }
    public void createStudent(Student student)
    {
        long start = System.currentTimeMillis();
        studentServiceImplementation.createStudent(student);
        System.out.println("Total turnaround time" + (System.currentTimeMillis() - start));

    }
}
