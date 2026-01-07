package ltd.pvt.shibam.BlogException.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ltd.pvt.shibam.BlogException.Entity.Emp;

public interface EmpRepository extends JpaRepository<Emp, Integer>{

	Optional<Emp> findByEmpName(String empName);
}
