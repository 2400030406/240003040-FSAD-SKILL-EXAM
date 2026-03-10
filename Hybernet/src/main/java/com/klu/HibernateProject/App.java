package com.klu.HibernateProject;

import java.util.List;

import org.hibernate.SessionFactory;

import com.klu.entity.Students;
import com.klu.dao.StudentDao;
import com.klu.util.StudentUtil;
public class App {
	public static void main(String[] args) {
		//SessionFactory sf=StudentUtil.getSessionFactory();
		Students s1 =new Students();
		s1.setName("Veera");
		StudentDao sdao= new StudentDao();
		sdao.saveStudent(s1);
		
		
		StudentDao sdao2=new StudentDao();
		List<Students>li=sdao2.getAllStudents();
		for(Students st:li) {
			System.out.println(st);
		}
		
		Students st2=new Students();
		st2.setName("Raja");
		sdao.updateStudents(st2);
		sdao.deleteStudents(2);
		
		List<Students>Li=sdao2.getAllStudents();
		for(Students st:Li) {
			System.out.println(st);
		}
	}

}