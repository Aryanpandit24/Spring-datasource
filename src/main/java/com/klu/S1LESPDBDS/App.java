package com.klu.S1LESPDBDS;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
    	ApplicationContext ac = new ClassPathXmlApplicationContext("beans.xml");
        StudentDao dao =(StudentDao) ac.getBean("dao");
        // insert
        Student s = new Student();
        s.setSid(101);
        s.setSname("Aryan");
        dao.insert(s);
        
        Student s1 = new Student();
        s1.setSid(102);
        s1.setSname("Vishal baby");
        dao.insert(s1);
        
          // retrieve
        
        dao.retrieve(101);
        dao.retrieve(102);
        
        // update 
        
        Student s2 = new Student();
        s2.setSid(102);
        s2.setSname("XYZ");
        dao.update(s2);
        
        //
        dao.retrieve(102);
        
        
        //delete 
       dao.delete(102);
    }
}
