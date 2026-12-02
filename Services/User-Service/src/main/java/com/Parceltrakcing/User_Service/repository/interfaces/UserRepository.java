package com.Parceltrakcing.User_Service.repository.interfaces;

import java.util.Optional;
import org.springframework.stereotype.Repository;
import com.Parceltrakcing.User_Service.model.User;

public interface UserRepository {

    boolean existsByEmail(String email);

    int saveUser(User user);

    Optional<User> findByEmail(String email);

    Optional<User> findByUserId(String userId);
}
