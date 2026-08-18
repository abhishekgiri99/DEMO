package service;

import com.example.AOPIntroDemo.entity.Student;
import org.springframework.stereotype.Service;

@Service
public  class StudentServiceImplementation implements StudentServiceInterface{

    @Override
    public void createStudent(Student student) {
        System.out.println("Student Created");
    }
}
