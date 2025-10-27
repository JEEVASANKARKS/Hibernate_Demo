package com;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchById {

	public static void main(String[] args) {
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
		Employee e=em.find(Employee.class, 1);
		System.out.println(e);
		Employee e1=em.find(Employee.class, 2);
		System.out.println(e1);

	}

}
