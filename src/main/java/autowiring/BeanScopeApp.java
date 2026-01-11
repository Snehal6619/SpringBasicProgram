package autowiring;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BeanScopeApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("scope.xml");
		BeanScope b=(BeanScope) con.getBean("c");
System.out.println("hashcode of b "+System.identityHashCode(b));
		
		BeanScope b1=(BeanScope) con.getBean("c");
		System.out.println("hashcode of b1  "+System.identityHashCode(b1));
		
		BeanScope b2=(BeanScope) con.getBean("c");
		System.out.println("hashcode of b2 "+System.identityHashCode(b2));
	}

}
