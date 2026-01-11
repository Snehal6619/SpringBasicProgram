package basicProgram;
import java.util.*;
public class CollectionDepdencyInjection {

	List<String> names;
	public void setNames(List<String> names)
	{
		this.names=names;
	}
	public void show()
	{
//		names.forEach(ele-> System.out.println(ele));
		
		Iterator i=names.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
	}
}
