package tech.creative.employee.service;

import org.springframework.stereotype.Service;
import tech.creative.employee.entity.Employee;
import tech.creative.employee.exception.InvalidLoginException;
import tech.creative.employee.model.LoginRequest;
import tech.creative.employee.model.EmployeeModel;
import tech.creative.employee.repository.EmployeeRepository;

import java.util.Optional;

@Service
public class LoginService
{
    private final EmployeeRepository employeeRepository;

    public LoginService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeModel performLogin(LoginRequest employeeModel)
    {
        Optional<Employee> employee = employeeRepository
                .findByUsernameAndPassword(employeeModel.getUsername(), employeeModel.getPassword());
        if (employee.isPresent()) {
            return makeResponse(employee.get());
        }
        else
            throw new InvalidLoginException("Invalid Credentials");
    }

    private EmployeeModel makeResponse(Employee employee)
    {
        return EmployeeModel.builder()
                .username(employee.getUsername())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .department(employee.getDepartment())
                .employeeId(employee.getEmployeeId())
                .build();
    }
}
