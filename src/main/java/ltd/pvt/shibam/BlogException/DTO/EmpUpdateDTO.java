package ltd.pvt.shibam.BlogException.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmpUpdateDTO {

	@Size(min = 1,message = "Ename Cannot be empty")
	private String empName;
	@Min(value = 10000,message = "Salary Must be Atleast 10000")
	private Double salary;
}
