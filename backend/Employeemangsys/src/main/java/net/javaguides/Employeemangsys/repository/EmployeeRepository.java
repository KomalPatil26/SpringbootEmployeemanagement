package net.javaguides.Employeemangsys.repository;

import net.javaguides.Employeemangsys.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
