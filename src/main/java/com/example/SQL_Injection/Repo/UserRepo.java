//package com.example.SQL_Injection.Repo;
//
//import com.example.SQL_Injection.Entity.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface UserRepo extends JpaRepository<User, Integer> {
//    List<User> findByUserName(String userName);
//
//    @Query("select u from User u where u.userName = :userName")
//    List<User> findAllUsersByUserName(@Param("userName") String userName);
//
//    @Query(value = "select * from user where user_name = :userName", nativeQuery = true)
//    List<User> findAllUsersByUserNameNative(@Param("userName") String userName);
//}
//


package com.example.SQL_Injection.Repo;

import com.example.SQL_Injection.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

    List<User> findByUserName(String userName);

    /*
    * using JPQL with parameterized query where input from the user will be considered as userName */
    @Query("select u from User u where u.userName = :userName")
    List<User> findAllUsersByUserName(@Param("userName") String userName);

    /*
     * using Native Query with parameterized query where input from the user will be considered as userName */
    @Query(value = "select * from user where user_name = :userName", nativeQuery = true)
    List<User> findAllUsersByUserNameNative(@Param("userName") String userName);
    @Query(value = "CALL find_user_by_name(:userName)", nativeQuery = true)
    List<User> findUsersByStoredProcedure(@Param("userName") String userName);
}
