package autowiring;

public class CompanyByType {

	 EmployeeByType employee;
	public void setEmployeeByType(EmployeeByType employee)
	{
		this.employee=employee;
	}
	public void show()
	{
		System.out.println("id="+employee.getId()+"\t"+employee.getName());
	}
}
