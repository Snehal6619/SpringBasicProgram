package basicProgram;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MapInjectionApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("test.xml");
		MapInjection mi=(MapInjection) con.getBean("m");
		mi.show();
	}

}
