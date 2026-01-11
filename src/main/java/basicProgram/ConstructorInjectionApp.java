package basicProgram;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ConstructorInjectionApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("test.xml");
//		ConstructorInjection ci=(ConstructorInjection) con.getBean("c");
//		
		ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("test.xml");
		ConstructorInjection cip=(ConstructorInjection)context.getBean("s1");
		
	}

}
