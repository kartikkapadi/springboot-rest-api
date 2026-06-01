package com.jsp.H2;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.H2.entity.Phone;
import com.jsp.H2.repo.PhoneDao;

@SpringBootApplication
public class H2Application {

	public static void main(String[] args) {
		//SpringApplication.run(H2Application.class, args);
		ConfigurableApplicationContext cac=SpringApplication.run(H2Application.class,args);
		
		PhoneDao dao=cac.getBean(PhoneDao.class);
		
		Phone p1=new Phone(101,"vivo",30000);
		Phone p2=new Phone(102,"iphone",32000);
	
		dao.saveAll(Arrays.asList(p1,p2));
		
	}

}
