package com.sergiherrero.TaskPro.spring.auth;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
  String username, password;
}
