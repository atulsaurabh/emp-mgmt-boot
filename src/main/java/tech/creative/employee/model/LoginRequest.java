package tech.creative.employee.model;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginRequest
{
    private String password;
    private String username;
}
