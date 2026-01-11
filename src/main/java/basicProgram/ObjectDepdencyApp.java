package basicProgram;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ObjectDepdencyApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext cn=new ClassPathXmlApplicationContext("test.xml");
		TargetClass tc=(TargetClass) cn.getBean("t");
		tc.show();

	}

}
