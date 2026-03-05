package org.springBasics;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
//    Employee employee=new Employee();
//    employee.setName("priya");
//    String msg=employee.greet();
//    System.out.println(msg);

//
//        ApplicationContext context=new AnnotationConfigApplicationContext("org.springBasics");
//        String [] bb=context.getBeanDefinitionNames();
//        Arrays.stream(bb).forEach(System.out::println);
//
//        Employee employee1=(Employee)context.getBean("employee");
//        employee1.setName("priya");
//        System.out.println(employee1.greet());
//
//        Employee e=context.getBean(Employee.class);
//        System.out.println(e.greet());
//
//        Employee e1=context.getBean("employee", Employee.class);
//        System.out.println(e1);




//        //student-->course
//
//        ApplicationContext context1=new AnnotationConfigApplicationContext("org.springBasics");
//        String[] beans=context1.getBeanDefinitionNames();
//        Arrays.stream(beans).forEach(System.out::println);
//
//        Courses c1=(Courses)context1.getBean("courses");
//        c1.setCourseName("spring");
//        c1.setCourseName("spring boot");
//        c1.setCourseName("hibernate");
//
//        Students students= (Students) context1.getBean("students");
//        students.setId(123L);
//        students.setName("shivaji");
//
//        System.out.println("-->"+students);
//        List<Courses> coursesList=students.getCoursesList();
//        coursesList.stream().forEach(System.out::println);

//        ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
//        GreetingService bean=context.getBean("greetingService",GreetingService.class);
//        bean.greet();
//
//        Employee bean1=context.getBean(Employee.class);
//        bean1.setName("shiva");
//        System.out.println(bean1.greet());

//        ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
//        BankService b1=context.getBean("bankService", BankService.class);
//        BankService b2=context.getBean("bankService", BankService.class);
//
//        System.out.println("BankService Objects:");
//        System.out.println(b1);
//        System.out.println(b2);
//        // Prototype example
//        Transaction t1 = context.getBean("transaction", Transaction.class);
//
//
//
//        System.out.println("Transaction Objects:");
//        System.out.println(t1);


        // scan the package where Mobile class is
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("org.springBasics");

        // get bean by type
        Mobile mobile = context.getBean(Mobile.class);

        // call some method if needed
        System.out.println("Using mobile bean...");

        // list all beans
        Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);

        // close context to trigger @PreDestroy
        context.close();

    }


}