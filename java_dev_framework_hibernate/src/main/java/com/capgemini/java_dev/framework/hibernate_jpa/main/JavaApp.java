package com.capgemini.java_dev.framework.hibernate_jpa.main;





import com.capgemini.java_dev.framework.hibernate_jpa.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class JavaApp {

//    public static void execution() {
//
//        EntityManagerFactory entityManagerFactory =
//                Persistence.createEntityManagerFactory("student");
//
//        EntityManager entityManager = entityManagerFactory.createEntityManager();
//        EntityTransaction entityTransaction = entityManager.getTransaction() ;
//        entityTransaction.begin();
//        Student student1 =new Student();
//        student1.setId(1);
//        student1.setName("Raja");
//        student1.setMailId("raja@gmail.com");
//        student1.setContactNumber(9876543211L);
//       
//        
//        Student student2 =new Student();
//        student2.setId(2);
//        student2.setName("Rani");
//        student2.setMailId("rani@gmail.com");
//        student2.setContactNumber(9876544341L);
//      
//        Student student3 =new Student();
//        student3.setId(3);
//        student3.setName("Rocky");
//        student3.setMailId("rocky@gmail.com");
//        student3.setContactNumber(98760976211L);
//       
//        Student student4 =new Student();
//        student4.setId(4);
//        student4.setName("Rama");
//        student4.setMailId("rama@gmail.com");
//        student4.setContactNumber(7896543211L);
//   
//        //entityManager.persist(student2);
//        
////        entityTransaction.commit();
//        
//        
//        Student student = entityManager.find(Student.class, 1);
//        if(student != null)
//        {
//        	System.out.println(student);
//        	student.setMailId("King@gmai.com");
//        	student.setContactNumber(8765432198L);
//        	entityManager.merge(student);
//        	System.out.println("Student Data Updated Successfully");
//        }
//        else {
//        	System.out.println("Student Data Not Fpund");
//        }
//        
//        Student data = entityManager.find(Student.class, 4);
//        entityManager.remove(data);
//     
//        entityTransaction.commit();
//        entityManager.close();
//        
//       
//
//    }
	public static void execution1() {

	    java.util.Scanner sc = new java.util.Scanner(System.in);

	    EntityManagerFactory entityManagerFactory =
	            Persistence.createEntityManagerFactory("student");

	    EntityManager entityManager = entityManagerFactory.createEntityManager();
	    EntityTransaction entityTransaction = entityManager.getTransaction();

	    System.out.println("Enter number of Employees:");
	    int n = sc.nextInt();

	    entityTransaction.begin();

	    for(int i = 1; i <= n; i++) {

	        System.out.println("\nEnter details for Employee " + i);

	        com.capgemini.java_dev.framework.hibernate_jpa.entity.Employee employee =
	                new com.capgemini.java_dev.framework.hibernate_jpa.entity.Employee();

	        System.out.println("Enter Employee Id:");
	        employee.setId(sc.nextInt());

	        sc.nextLine();

	        System.out.println("Enter Employee Name:");
	        employee.setName(sc.nextLine());

	        System.out.println("Enter Employee Email:");
	        employee.setEmail(sc.nextLine());

	        System.out.println("Enter Employee Salary:");
	        employee.setSalary(sc.nextDouble());

	        entityManager.persist(employee);
	    }

	    entityTransaction.commit();

	    System.out.println("\nAll Employee Data Inserted Successfully");

	    entityManager.close();
	    sc.close();
	}
}
