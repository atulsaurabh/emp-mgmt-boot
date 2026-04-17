package tech.creative.employee.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.creative.employee.model.EmployeeModel;
import tech.creative.employee.model.EmployeePasswordModel;
import tech.creative.employee.service.EmployeeService;

@RestController
@RequestMapping("${app.base-url}/employee")
public class EmployeeController
{
    private EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @PostMapping
    public ResponseEntity<EmployeeModel> addEmployee(@RequestBody EmployeePasswordModel employeePasswordModel)
    {
        return ResponseEntity.ok(employeeService.addEmployee(employeePasswordModel));
    }

    @DeleteMapping(value = "/{employeeId}")
    public ResponseEntity<?> deleteEmployee(@PathVariable(name = "employeeId")String employeeId)
    {
        employeeService.deleteEmployee(employeeId);
        return ResponseEntity.ok().build();
    }
}

