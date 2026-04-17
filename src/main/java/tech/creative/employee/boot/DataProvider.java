package tech.creative.employee.boot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import tech.creative.employee.entity.Employee;
import tech.creative.employee.repository.EmployeeRepository;

import java.util.List;
import java.util.logging.Logger;

@Component
public class DataProvider implements CommandLineRunner
{
    private final EmployeeRepository employeeRepository;
    private Logger logger = Logger.getLogger(DataProvider.class.getName());
    public DataProvider(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) throws Exception
    {
        try {
            employeeRepository.deleteAll();
            Employee one = Employee.builder()
                    .firstName("John")
                    .lastName("Doe")
                    .username("johndoe")
                    .password("johndoe1234")
                    .department("Mechanical")
                    .email("jhon.doe@hotmail.com")
                    .build();
            Employee two = Employee.builder()
                    .firstName("Rakesh")
                    .lastName("Patel")
                    .username("patel.rakesh")
                    .password("R@k3sh1234")
                    .department("CSE")
                    .email("rakesh.patel@gmail.com")
                    .build();
            Employee three = Employee.builder()
                    .firstName("Varun")
                    .lastName("Shrivastava")
                    .username("varun_shrivastava")
                    .password("varun@1234")
                    .department("CIVIL")
                    .email("shrivastava.varun1234@gmail.com")
                    .build();
            employeeRepository.saveAll(List.of(one, two, three));
            logger.info("Data loaded successfully");
        }
        catch (Exception e)
        {
            logger.severe(e.getMessage());
        }

    }
}
