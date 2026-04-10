package com.dosw.Sportlife.controller.dtos.response;

import com.dosw.Sportlife.core.models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CartResponseDTO {
    private String id;
    private User user;
}
