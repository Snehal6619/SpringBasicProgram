package basicProgram;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SetterInjectionApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("test.xml");
		SetterInjection si=(SetterInjection) con.getBean("s");
		si.show();
	}

}
