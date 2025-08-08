package in.sp.main.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import in.sp.main.entities.Employee;

public interface EmpRepositry extends JpaRepository<Employee, Long> {
	

}
