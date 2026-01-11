package autowiring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClientAppAutoDetect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("autowiring.xml");
		CompanyAutoDetect cbc=(CompanyAutoDetect) con.getBean("company3");
		cbc.show();
	}

}
