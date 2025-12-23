package com.sahil.config;

// import org.springframework.beans.factory.annotation.Qualifier;
// import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
// import org.springframework.context.annotation.Primary;
// import org.springframework.context.annotation.Scope;

// import com.sahil.Alien;
// import com.sahil.Computer;
// import com.sahil.Desktop;
// import com.sahil.Laptop;

@Configuration
@ComponentScan("com.sahil")
public class AppConfig {
    
    // @Bean
    // // public Alien alien(@Qualifier("laptop") Computer computer) 
    // public Alien alien( Computer computer) {
    //     Alien alien = new Alien();
    //     alien.setAge(23);
    //     alien.setComputer(computer);
    //     return alien;
    // }



    
    // @Bean(name = "computer2")
    // We can give multiple names to same bean
    // @Bean(name = {"desktop", "computer2"})
    // Default name is name of method i.e. desktop in this case
    // @Bean
    // // @Scope("prototype") // By default scope will be singleton
    // public Desktop desktop() {
    //     return new Desktop();
    // }

    // @Bean
    // @Primary
    // public Laptop laptop() {
    //     return new Laptop();
    // }
}
