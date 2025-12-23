package com.sahil;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
// import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.sahil.config.AppConfig;

public class App 
{
    public static void main( String[] args )
    { 
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        Alien alien = context.getBean(Alien.class);
        // alien.setAge(21); Dont set here set age in appconfig
        System.out.println("Age of Alien: " + alien.getAge());
        alien.code();


        // Desktop  desktop = context.getBean(Desktop.class);
        // desktop.compile();
        // Desktop  desktop1 = context.getBean(Desktop.class);
        // desktop1.compile();
    }
}
