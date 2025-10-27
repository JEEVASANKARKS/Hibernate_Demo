package com;

import java.util.List;

import jakarta.persistence.*;

public class FetchOnlyName {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
		Query q=em.createQuery("select e.name from Employee e");
		
		List<Employee> l= q.getResultList();
		
		System.out.println(l);

	}

}
