package com.Parceltrakcing.User_Service.repository.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import com.Parceltrakcing.User_Service.model.User;
import com.Parceltrakcing.User_Service.repository.interfaces.UserRepository;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Repository
@RequiredArgsConstructor
@Slf4j
public class UserRepositoryImpl implements UserRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    private static final String INSERT_USER_SQL = """
        INSERT INTO users_db
        (user_id, name, phone, role, gender, email, password)
        VALUES
        (:userId, :name, :phone, :role, :gender, :email, :password)
        """;

    @Override
    public boolean existsByEmail(String email) {

        String sql = "SELECT COUNT(*) FROM users_db WHERE email = :email";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("email", email);
        Integer count = namedParameterJdbcTemplate.queryForObject(
                sql, params, Integer.class);
        return count != null && count > 0;
 }

    @Override
    public int saveUser(User user) {

        log.info("Saving user record");
        MapSqlParameterSource params = new MapSqlParameterSource();

        params.addValue("userId", user.getUserId());
        params.addValue("name", user.getName());
        params.addValue("phone", user.getPhone());
        params.addValue("role", user.getRole());
        params.addValue("gender", user.getGender());
        params.addValue("email", user.getEmail());
        params.addValue("password", user.getPassword());

        return namedParameterJdbcTemplate.update(INSERT_USER_SQL, params);
   }

    @Override
    public Optional<User> findByEmail(String email) {

        String sql = "SELECT * FROM users_db WHERE email = :email";
        log.info("Finding user by email");

        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("email", email);

        List<User> users = namedParameterJdbcTemplate.query(
                sql,
                params,
                new BeanPropertyRowMapper<>(User.class)
        );
        return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
   }

    @Override
    public Optional<User> findByUserId(String userId) {

        String sql = "SELECT * FROM users_db WHERE user_id = :userId";

        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("userId", userId);

        List<User> users = namedParameterJdbcTemplate.query(
                sql,
                params,
                new BeanPropertyRowMapper<>(User.class)
        );
        log.info("Finding user by userId");
        return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
    }
}