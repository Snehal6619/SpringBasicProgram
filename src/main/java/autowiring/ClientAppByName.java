package autowiring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClientAppByName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("autowiring.xml");
		CompanyByName cbn=(CompanyByName) con.getBean("company");
		cbn.show();
	}

}
