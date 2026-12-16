package com.llopsdev.passaplantao.dto;

import com.llopsdev.passaplantao.enums.Role;

public record LoginResponseDTO(
        String name,
        Role role,
        String token
) {

}
