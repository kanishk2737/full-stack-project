package in.sp.main.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Employee;
import in.sp.main.repositry.EmpRepositry;

@Service
public class EmployeeServiceImp implements EmployeeService {
	
	  @Autowired
     private EmpRepositry empRepositry;
	  

	@Override
	public String creatEmployee(Employee employee) {
		
	//	Employee emp = new Employee();
		empRepositry.save(employee);
		
				return "Saved succesfully";	
	}

	@Override
	public List<Employee> showEmployees() {
		
	List<Employee> employeEntity =	empRepositry.findAll();
	
	List<Employee> employlist = new ArrayList<>();
	for(Employee EmployeEntity : employlist ) {
		
		Employee emplist = new Employee();
		emplist.setName(EmployeEntity.getName());
		emplist.setGmail(EmployeEntity.getGmail());
		emplist.setNumber(EmployeEntity.getNumber());
		
		
		employlist.add(emplist);
	}
		
		return employeEntity;
	}

	@Override
	public boolean deleteEmployee(Long id) {
		
		Employee empdelet = empRepositry.findById(id).get();
		
		empRepositry.delete(empdelet);
		
		return true ;
	}

	@Override
	public String updateEmploye(long id, Employee employee) {
		Employee exsitingEmployee = empRepositry.findById(id).get();
		exsitingEmployee.setName(employee.getName());
		exsitingEmployee.setGmail(employee.getGmail());
		exsitingEmployee.setNumber(employee.getNumber());
		empRepositry.save(exsitingEmployee);
		return "Updated Succesfully";
			}

	@Override
	public Employee EmployebyID(Long id) {
	Employee employeidEmployee =empRepositry.findById(id).get();
	
		return employeidEmployee;
	}

	
}
