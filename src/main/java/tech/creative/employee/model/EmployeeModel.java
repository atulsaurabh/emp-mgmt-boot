package tech.creative.employee.model;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class EmployeeModel
{
    private String employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String department;
    private String username;
}
