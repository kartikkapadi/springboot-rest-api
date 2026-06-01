package com.jsp.Springcustommethod;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.jsp.Springcustommethod.entity.Student;
import com.jsp.Springcustommethod.repo.StudentDao;

@SpringBootApplication
public class SpringcustommethodApplication {

	public static void main(String[] args) {
		//  SpringApplication.run(SpringcustommethodApplication.class, args);
		ConfigurableApplicationContext cac = SpringApplication.run(SpringcustommethodApplication.class, args);
	    StudentDao dao = cac.getBean(StudentDao.class);
//	    
//    Student s1 = new Student(101, "Yogesh", 23);
//	    Student s2 = new Student(102, "Ram", 24);
//    Student s3 = new Student(103, "Sham", 21);
//    Student s4 = new Student(104, "Viki", 23);
//	    
//	    
//	        dao.saveAll(Arrays.asList(s1,s2,s3,s4));
	        
	    
	    
//	    Sort by = by.Sort();
	    
//	    PageRequest pr = PageRequest.of(0, 2);
//	    org.springframework.data.domain.Page<Student> all = dao.findAll(pr);
	//    
//	    List<Student> content = all.getContent();
//	    for(Student s : content)
//	      System.out.println(s);
//	    
//	    List<Student> byName = dao.findByName("Ram");
//	        for(Student s : byName)
//	        System.out.println(s);
	        
//	        List<Student> list=dao.removebeasedonNames("Ram");
//	        for(Student e:list)
//	        	System.out.println(e);
	    
	        List<Student> list=dao.removedatabasedonname("Ram");
	        for(Student s:list)
	        	System.out.print(s);
	        
	}

}

