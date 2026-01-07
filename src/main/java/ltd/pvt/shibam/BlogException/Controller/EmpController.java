package ltd.pvt.shibam.BlogException.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import ltd.pvt.shibam.BlogException.DTO.EmpUpdateDTO;
import ltd.pvt.shibam.BlogException.Entity.Emp;
import ltd.pvt.shibam.BlogException.Service.EmpService;

@RestController
@RequestMapping("/api/emp")
public class EmpController {

	@Autowired
	EmpService empService;
	
	 @PostMapping("/add")
	public String add(@Valid @RequestBody Emp emp) {
		
		 return empService.addEmp(emp);
	}
	 
	 @GetMapping("/get/{empId}")
	 public Emp getEmp(@PathVariable Integer empId) {
		 
		 return empService.getEmp(empId);
	 }
	 
	 @PutMapping("/update/{id}")
	 public String UpdatedEmp(@Valid @RequestBody EmpUpdateDTO updatedEmp,@PathVariable Integer id) {
		 
		 return empService.updateEmp(updatedEmp, id);
	 }
	 
	
}
