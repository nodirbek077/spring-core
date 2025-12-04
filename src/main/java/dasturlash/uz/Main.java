package dasturlash.uz;

import dasturlash.uz.injection.constructor.Lesson;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        AbstractApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");
        Lesson lesson = (Lesson) context.getBean("lesson");
        System.out.print(lesson);
    }
}