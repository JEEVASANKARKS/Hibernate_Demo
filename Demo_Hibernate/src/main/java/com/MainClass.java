package com;

import jakarta.persistence.*;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee();
		e.setId(2);
		e.setName("Logesh");
		e.setJob("Java Developer");
		e.setGender("Male");
		e.setSal(35000);
		
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		et.begin();
		em.persist(e);
		et.commit();
		System.out.println("Data saved");
		
	}
}
