package codingShuttleWeek2.practical.controllers;

import codingShuttleWeek2.practical.dto.EmployeeDto;
import codingShuttleWeek2.practical.entities.EmployeeEntity;
import codingShuttleWeek2.practical.repositories.EmployeeRepository;
import codingShuttleWeek2.practical.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

//    @GetMapping(path = "/getSecret")
//    public String getMySuperSecret(){
//        return "Secret Message : balle balle maradchod";
//    }

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/{employeeID}")
    public EmployeeDto getEmployeeById(@PathVariable(name = "employeeID") Long id){
        return employeeService.getEmployeeById(id);
    }

    @GetMapping
    public List<EmployeeDto> getAllEmployees (@RequestParam(required = false) Integer age,
                                                 @RequestParam(required = false) String sortby){
        return employeeService.getAllEmployees();
    }

    @PostMapping
    public EmployeeDto createEmployee (@RequestBody EmployeeDto inputEmployee){
        return employeeService.createEmployee(inputEmployee);
    }

    @PutMapping(path = "/{employeeId}")
    public EmployeeDto updateEmployeeById (@RequestBody EmployeeDto employeeDto , @PathVariable Long employeeId){
        return employeeService.updateEmployeeById(employeeId, employeeDto);
    }



}
