package basicProgram;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CollectionDepdencyInjectionApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("test.xml");
		CollectionDepdencyInjection cdi=(CollectionDepdencyInjection) con.getBean("colle");
		cdi.show();
	}

}
