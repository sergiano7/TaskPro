package com.sergiherrero.TaskPro.spring.utils;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.context.annotation.Bean;

public class PasswordUtils {
  private static PasswordUtils instance;
  public static PasswordUtils getInstance() {
    if (instance == null) {
      instance = new PasswordUtils();
    }
    return instance;
  }
  public String hashPassword(String password) {
    return BCrypt.hashpw(password, BCrypt.gensalt());
  }
  private boolean checkPassword(String password, String hashedPassword) {
    return BCrypt.checkpw(password, hashedPassword);
  }
}
