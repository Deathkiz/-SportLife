package com.dosw.Sportlife.controller.dtos.request;

import com.dosw.Sportlife.core.models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CartRequestDTO {
    private String id;
    private User user;
}
