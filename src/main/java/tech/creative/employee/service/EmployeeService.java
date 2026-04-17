package tech.creative.employee.service;

import org.springframework.stereotype.Service;
import tech.creative.employee.entity.Employee;
import tech.creative.employee.exception.EmployeeNotExistsException;
import tech.creative.employee.model.EmployeeModel;
import tech.creative.employee.model.EmployeePasswordModel;
import tech.creative.employee.repository.EmployeeRepository;

@Service
public class EmployeeService
{
    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public EmployeeModel addEmployee(EmployeePasswordModel employeeModel)
    {
        Employee employee = createEmployee(employeeModel);
        Employee savedEmployee = employeeRepository.save(employee);
        return EmployeeModel.builder()
                .employeeId(savedEmployee.getEmployeeId())
                .firstName(savedEmployee.getFirstName())
                .lastName(savedEmployee.getLastName())
                .email(savedEmployee.getEmail())
                .department(savedEmployee.getDepartment())
                .username(savedEmployee.getUsername())
                .build();
    }

    private Employee createEmployee(EmployeePasswordModel employeeModel)
    {
        return Employee.builder()
                .firstName(employeeModel.getFirstName())
                .lastName(employeeModel.getLastName())
                .email(employeeModel.getEmail())
                .department(employeeModel.getDepartment())
                .username(employeeModel.getUsername())
                .password(employeeModel.getPassword())
                .build();
    }

    public void deleteEmployee(String employeeId)
    {
        try {
            employeeRepository.deleteById(employeeId);
        }
        catch (Exception e)
        {
            throw new EmployeeNotExistsException(String.format("Employee with id %s not found", employeeId));
        }
    }
}
