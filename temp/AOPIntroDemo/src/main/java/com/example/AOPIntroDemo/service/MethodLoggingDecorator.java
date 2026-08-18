package service;

import com.example.AOPIntroDemo.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class MethodLoggingDecorator implements StudentServiceInterface{
    public MethodLogging methodLogging;
    TimeLoggingDecorator timeLoggingDecorator;
    public MethodLoggingDecorator(MethodLogging methodLogging, TimeLoggingDecorator studentServiceImplementation)
    {
        this.methodLogging = methodLogging;
        this.timeLoggingDecorator = timeLoggingDecorator;
    }
    @Override
    public void createStudent(Student student) {
        methodLogging.loggingClassAndMethod("Student Service", "createStudent");
        timeLoggingDecorator.createStudent(student);
    }
}
