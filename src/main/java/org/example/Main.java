package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        String config_loc = "applicationContext.xml";

        ApplicationContext context = new ClassPathXmlApplicationContext(config_loc);

        System.out.println("*****Student Detail*****");
        Student std1 = (Student) context.getBean("stdId1");
        std1.display();

        System.out.println("-------------------------------------------------");

        Student std2 = (Student) context.getBean("stdId2");
        std2.display();
        System.out.println("-------------------------------------------------");
        System.out.println();

        System.out.println("*****Employee Detail*****");
        Employee emp1 = (Employee) context.getBean("empId1");
        emp1.display();
    }
}