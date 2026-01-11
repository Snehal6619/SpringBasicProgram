package autowiring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClientAppByConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("autowiring.xml");
		CompanyByConstructor cbc=(CompanyByConstructor) con.getBean("company2");
		cbc.show();
	}

}
