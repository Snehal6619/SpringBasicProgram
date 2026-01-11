package basicProgram;

import java.util.*;

public class MapInjection {

	Map<Integer,String>emp;
	public void setEmp(Map<Integer,String>emp)
	{
		this.emp=emp;
	}
	public void show()
	{
		Set<Map.Entry<Integer, String>> ent=emp.entrySet();
		for(Map.Entry<Integer, String>obj:ent)
		{
			System.out.println("id="+obj.getKey()+"name="+obj.getValue());
		}
	}
}
