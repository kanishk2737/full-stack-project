package in.sp.main.service;

import java.util.List;

import in.sp.main.entities.Employee;

public interface EmployeeService {
	String creatEmployee(Employee employee);
	List<Employee> showEmployees();
	boolean deleteEmployee(Long id);
	String updateEmploye(long id ,Employee employee);
	Employee EmployebyID(Long id);

}
