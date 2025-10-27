package com;

import jakarta.persistence.*;

public class FetchByName {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		
		Query q=em.createQuery("select e from Employee e where e.name = 'jeeva' ");
		
		Object o= q.getSingleResult();  //employee
		
		Employee e=(Employee) o;
		
		System.out.println(e);

	}

}
