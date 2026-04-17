package tech.creative.employee.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "employee")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Employee
{
    @Id
    private String employeeId;
    private String firstName;
    private String lastName;
    private String email;
    @Indexed
    private String password;
    private String department;
    @Indexed(unique = true)
    private String username;
}
