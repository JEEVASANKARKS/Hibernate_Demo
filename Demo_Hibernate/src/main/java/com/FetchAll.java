package com;


import java.util.List;

import jakarta.persistence.*;

public class FetchAll {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
		Query q=em.createQuery("select e from Employee e");
		
		List<Employee> list = q.getResultList();
		
		for(Employee e: list) {
			System.out.println(e);
		}
		

	}

}
