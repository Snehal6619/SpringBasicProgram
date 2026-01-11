package practiceAutowiring;

public class TargetClass {

	DependentClass dc;
	public void setDc(DependentClass dc)
	{
		this.dc=dc;
	}
	public void show()
	{
		System.out.println("id="+dc.getId()+"name="+dc.getName()+"salary="+dc.getSal());
		
	}
}
