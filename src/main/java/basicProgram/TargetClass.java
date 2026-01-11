package basicProgram;

public class TargetClass {
	DepdentClass dc;

	public void setDc(DepdentClass dc)
	{
		this.dc=dc;
	}
	public void show()
	{
		System.out.println("id ="+dc.getId()+"name ="+dc.getName());
	}

	
}
