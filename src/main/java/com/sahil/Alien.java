package com.sahil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
// import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien {

    @Value("21")
    private int age;

    @Autowired
    // @Qualifier("laptop")
    // Now using primary on top if Laptop class
    private Computer computer;
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("Setter called for Alien:Age");
        this.age = age;
    }

    public Alien() {
        System.out.println("Alien object created");
    }

    // @ConstructorProperties( {"age", "computer"})
    // public Alien(int age, Computer computer) {
    //     System.out.println("Parameter Constructor called : Alien(age, computer)");
    //     this.age = age;
    //     this.computer = computer;
    // }

    public void code() {
        System.out.println("Alien is coding...");
        computer.compile();
    }

    public Computer getComputer() {
        return computer;
    }

    public void setComputer(Computer computer) {
        System.out.println("Setter called for Alien:computer");
        this.computer = computer;
    }
}
