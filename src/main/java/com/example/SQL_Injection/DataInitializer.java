package com.example.SQL_Injection;

import com.example.SQL_Injection.Entity.User;
import com.example.SQL_Injection.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.ArrayList;
import java.util.List;

@Configuration
@EnableJpaRepositories
public class DataInitializer {

    @Autowired
    private UserRepo userRepo;

    @Bean
    CommandLineRunner init() {
        return args -> {
            List<User> userList = new ArrayList<>();
            userList.add(new User(1, "AAA", "123455678",10000));
            userList.add(new User(2, "BBB", "235677",20000));
            userList.add(new User(3, "CCC", "7757456535",30000 ));
            userList.add(new User(4, "AAA", "34467858",40000 ));
            userList.add(new User(5, "DDD", "3575668",50000 ));
            userList.add(new User(6, "AAA","36758754", 60000 ));

            for (User user : userList) {
                checkAndSaveUser(user);
            }
        };
    }

    public void checkAndSaveUser(User user) {
        if (!userRepo.existsById(user.getId())) {
            userRepo.save(user);
        }
    }
}
