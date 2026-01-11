package autowiring;

import basicProgram.DepdentClass;

public class CompanyAutoDetect {

	 EmployeeAutoDetect employee;
	public void setEmployeeAutoDetect(EmployeeAutoDetect employee)
	{
		this.employee=employee;
	}
	public void show()
	{
		System.out.println("id="+employee.getId()+"\t"+employee.getName());
	}
}


