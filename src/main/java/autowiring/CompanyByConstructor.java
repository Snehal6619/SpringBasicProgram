package autowiring;

public class CompanyByConstructor {

	 EmployeeByConstructor employee;
	public void setEmployeeByConstructor(EmployeeByConstructor employee)
	{
		this.employee=employee;
	}
	public void show()
	{
		System.out.println("id="+employee.getId()+"\t"+employee.getName());
	}
}
