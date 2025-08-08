package in.sp.main.controller;




import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entities.Employee;
import in.sp.main.service.EmployeeService;

@RestController
@CrossOrigin("http://localhost:3000/")
public class Empcontroller {
	
	//Dependency injection
	@Autowired
     private EmployeeService employeeService ;
	
	@GetMapping("employee")
	public List<Employee> getallEmployees()
	{
		
		return employeeService.showEmployees();
	}
	
	@PostMapping("employee")
	public String CreateEmployee(@RequestBody Employee emp) {
		
		return  employeeService.creatEmployee(emp);
		}
	
	
	@DeleteMapping("employee/{id}")
public String deleteEmploye(@PathVariable Long id) {
	if(	employeeService.deleteEmployee(id)) {
		return "Delete Succesfully";
	}
	return "Not found";
	
			
	}
	@PutMapping("employee/{id}")
	public String putmethodName(@PathVariable long id,@RequestBody Employee employee) {
		
		return employeeService.updateEmploye(id, employee);
		}
	
	@GetMapping("employee/{id}")
	public Employee getEmployebyID(@PathVariable long id) {
		
		return employeeService.EmployebyID(id);
		
	}
	
}
