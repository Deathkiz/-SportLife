package com.dosw.Sportlife.controller.dtos.request;

import com.dosw.Sportlife.core.models.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {
    private String name;
    private String email;
    private String password;
    private Role role;
    private LocalDateTime createdAt;
}
