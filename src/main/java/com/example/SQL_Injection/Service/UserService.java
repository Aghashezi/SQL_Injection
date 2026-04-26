package com.example.SQL_Injection.Service;

import com.example.SQL_Injection.Entity.User;
import com.example.SQL_Injection.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @PersistenceContext
    private EntityManager entityManager;

    public List<User> findByUserName(String userName){
        return userRepo.findByUserName(userName);
    }

    public List<User> findAllUsersByUserName(String userName){
        return userRepo.findAllUsersByUserName(userName);
    }

    public List<User> findAllUsersByUserNameNative(String userName){
        return userRepo.findAllUsersByUserNameNative(userName);
    }

    public List<User> findAllUsersByUser(String userName){
        return userRepo.findUsersByStoredProcedure(userName);
    }

    public List<User> findByNativeEmployee(String userName){

        // sql injection attack
        Query query=entityManager.createNativeQuery("SELECT * FROM user WHERE user_name ='"+userName+"'",User.class);


//        Query query = entityManager.createNativeQuery("SELECT * FROM user WHERE user_name = :userName", User.class);
//        query.setParameter("userName", userName);
        return query.getResultList();
    }
}
