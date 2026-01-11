package autowiring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClientAppByType {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("autowiring.xml");
		CompanyByType cbt=(CompanyByType) con.getBean("company1");
		cbt.show();
	}

}
