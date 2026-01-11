package basicProgram;


public class ConstructorInjection {
// default constructor
//	public ConstructorInjection()
//	{
//		System.out.println("I am Constructor");
//	}

	//parameterized Constructor
	public ConstructorInjection(int id ,String name)
	{
		System.out.println("I am Paramterized con");
		System.out.println("id ="+id+"name ="+name);
	}

}
