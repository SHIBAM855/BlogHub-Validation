package ltd.pvt.shibam.BlogException.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ltd.pvt.shibam.BlogException.DTO.EmpUpdateDTO;
import ltd.pvt.shibam.BlogException.Entity.Emp;
import ltd.pvt.shibam.BlogException.Exception.EmpAlreadyExistException;
import ltd.pvt.shibam.BlogException.Exception.NoSuchEmpExistException;
import ltd.pvt.shibam.BlogException.Repository.EmpRepository;

@Service
public class EmpService {

	@Autowired
	EmpRepository empRepository;
	
	public String addEmp(Emp e) {
		
		Emp exisEmp=empRepository.findByEmpName(e.getEmpName()).orElse(null);
		
		if(exisEmp!=null) {
			throw new EmpAlreadyExistException("Emp with Name :"+ e.getEmpName()+" Already Exists");
		}
		empRepository.save(e);
		return "Emp Saved Successfully";
	}
	
	public Emp getEmp(Integer id) {
		
		Emp exisEmp=empRepository.findById(id).orElse(null);
		
		if(exisEmp==null) {
			throw new NoSuchEmpExistException("Emp with id :"+id +" Does Not Exists");
		}
		return exisEmp;
	}
	
	public String updateEmp(EmpUpdateDTO updatedEmp, Integer id) {
		
		Emp existEmp=empRepository.findById(id).orElse(null);
		
		if(existEmp==null) {
			throw new NoSuchEmpExistException("Emp with id :"+id +" Does Not Exists");
		}
		
		if(updatedEmp.getEmpName()==null && updatedEmp.getSalary()==null) {
			throw new RuntimeException("Empty Object Not Allowed For Updated");
		}
		
		if(updatedEmp.getEmpName()!=null && updatedEmp.getEmpName().isBlank()) {
			throw new RuntimeException("Ename cannot be just Space");
		}
		String newName=updatedEmp.getEmpName();
		
		if(newName != null && !newName.equals(existEmp.getEmpName())) {
			
			Optional<Emp>optEmp=empRepository.findByEmpName(newName);
			
			if(!optEmp.isEmpty()) {
				
				throw new EmpAlreadyExistException("Emp with Name :"+newName+" Already Exists");
			}
			
			existEmp.setEmpName(newName);
		}
		
		if(updatedEmp.getSalary()!=null) {
			
			existEmp.setSalary(updatedEmp.getSalary());
		}
		
		empRepository.save(existEmp);
		
		return "Emp Uppdated Sucessfully";
	}
}
