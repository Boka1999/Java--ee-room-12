package com.digi.repository.imp;

import com.digi.controller.model.User;
import com.digi.enams.Status;
import com.digi.repository.UserRepository;
import com.digi.util.MyDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepositoryJdbc implements UserRepository {

    @Override
    public void save(User user) {
        Connection connection = MyDataSource.getConnection();
        try {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("insert into user values (?,?,?,?,?,?,?,?,?)");
            preparedStatement.setInt(1, user.getUserId());
            preparedStatement.setString(2, user.getName());
            preparedStatement.setString(3, user.getPassword());
            preparedStatement.setInt(4, user.getYear());
            preparedStatement.setString(5, user.getEmail());
            preparedStatement.setString(6, user.getPassword());
            preparedStatement.setString(7, user.getVerifyCode());
            preparedStatement.setString(8, user.getResetToken());
            preparedStatement.setString(9, String.valueOf(user.getStatus()));
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public User getUserByEmail(String email) {
        Connection connection = MyDataSource.getConnection();
        try {
            PreparedStatement preparedStatement = connection
                    .prepareStatement("select * from users where email = ?  ");
            preparedStatement.setString(1, email);
            ResultSet resultSet = preparedStatement.executeQuery();
           return extractUser(resultSet);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    private User extractUser(ResultSet resultSet) throws SQLException {
        if (resultSet.next()) {
            User user = new User();
            user.setUserId(resultSet.getInt("user_id"));
            user.setName(resultSet.getString("first_name"));
            user.setPassword(resultSet.getString("last_name"));
            user.setYear(resultSet.getInt("year"));
            user.setEmail(resultSet.getString("email"));
            user.setPassword(resultSet.getString("password"));
            user.setVerifyCode(resultSet.getString("verification_code"));
            user.setResetToken(resultSet.getString("reset_token"));
            String status = resultSet.getString("status");
            Status statusDb =Enum.valueOf(Status.class, status);
            user.setStatus(statusDb);
            return user;
        }
        return null;
}
}