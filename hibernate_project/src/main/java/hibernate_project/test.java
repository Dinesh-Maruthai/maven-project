package hibernate_project;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class test {
	public static void main(String args[]) {
		Configuration con = new Configuration();
		
		con.configure(); //loading default hibernate config file
		
		SessionFactory sef = con.buildSessionFactory(); //this is to validate
		System.out.println(sef);
	}
}
