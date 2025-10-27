package com;

import jakarta.persistence.*;

public class Update {

	public static void main(String[] args) {
		
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("dev");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Employee e=em.find(Employee.class, 1);
		
		if(e!=null) {
			e.setSal(20000);
			e.setJob("Frontend Developer");
			
			et.begin();
			em.merge(e);
			et.commit();
			System.out.println("Data updated");
		}
		else {
			System.out.println("Id is Not Found !!");
		}
	}

}
