package autowiring;

public class CompanyByName {

	 EmployeeByName employee;
	public void setEmployeeByName(EmployeeByName employee)
	{
		this.employee=employee;
	}
	public void show()
	{
		System.out.println("id="+employee.getId()+"\t"+employee.getName());
	}
}
