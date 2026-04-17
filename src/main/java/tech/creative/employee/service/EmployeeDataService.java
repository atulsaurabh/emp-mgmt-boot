package tech.creative.employee.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tech.creative.employee.entity.Employee;
import tech.creative.employee.model.EmployeeModel;
import tech.creative.employee.repository.EmployeeRepository;

@Service
public class EmployeeDataService
{
    private final EmployeeRepository employeeRepository;
    public EmployeeDataService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    public Page<EmployeeModel> getAllEmployees(Pageable pageable)
    {
       Page<Employee> employees = employeeRepository.findAll(pageable);
        Page<EmployeeModel> result = employees.map(emp -> EmployeeModel.builder()
                .employeeId(emp.getEmployeeId())
                .firstName(emp.getFirstName())
                .lastName(emp.getLastName())
                .email(emp.getEmail())
                .department(emp.getDepartment())
                .username(emp.getUsername())
                .build()
        );
        return result;
    }
}
