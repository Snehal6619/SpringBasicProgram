package practiceAutowiring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClientApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("test1.xml");
		TargetClass tc=(TargetClass) con.getBean("t");
		tc.show();
	}

}
