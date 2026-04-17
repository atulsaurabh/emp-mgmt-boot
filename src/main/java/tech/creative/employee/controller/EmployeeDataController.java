package tech.creative.employee.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.creative.employee.model.EmployeeModel;
import tech.creative.employee.service.EmployeeDataService;

@RestController
@RequestMapping("${app.base-url}/employee/data")
public class EmployeeDataController
{
    private final EmployeeDataService employeeDataService;
    public EmployeeDataController(EmployeeDataService employeeDataService) {
        this.employeeDataService = employeeDataService;
    }

    @GetMapping
    public Page<EmployeeModel> getPaginatedEmployeeData(Pageable pageable)
    {
        return employeeDataService.getAllEmployees(pageable);
    }
}
