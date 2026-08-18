package service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MethodLogging {
    public void loggingClassAndMethod(String methodName, String className)
    {
        System.out.println("Class Name is" + className + "AND Method is" + methodName);
    }
}
