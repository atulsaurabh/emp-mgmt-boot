package tech.creative.employee.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.creative.employee.model.LoginRequest;
import tech.creative.employee.model.EmployeeModel;
import tech.creative.employee.service.LoginService;

@RestController
@RequestMapping("${app.base-url}/login")
public class LoginController
{
    private final LoginService loginService;
    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping
    public ResponseEntity<EmployeeModel> login(@RequestBody LoginRequest loginRequest)
    {
       return ResponseEntity.ok(loginService.performLogin(loginRequest));
    }
}
