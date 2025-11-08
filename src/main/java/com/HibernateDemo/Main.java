//JPA (Jakarta Persistence API) — not the old, Hibernate-native SessionFactory setup.
package com.HibernateDemo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;

public class Main {
    public static void main(String[] args){

        // creating the object to be inserted
        Student s1= new Student();
        s1.setsId(7);
        s1.setsName("Rahul");
        s1.setAge(49);
        //here em and emf are the resources so must be closed at the end to prevent leakage

        // step 1: use create entityManagerFactory and then entityFactory
        try(EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-demo-unit"))
        {
            // insert
            try(EntityManager em= emf.createEntityManager()) {
                // step 2: start using entity manager object directly and describe transaction-boundaries
                em.getTransaction().begin();
                em.persist(s1); // txn has been done in acc. with ACID properties - DBMS
                em.getTransaction().commit(); // commiting a txn is mandate
                System.out.println("A new student has been added in the student table.");
            }catch(RuntimeException e) {
                System.out.println("Error occurred: " + e.getMessage());
            }

            //read
            try(EntityManager em= emf.createEntityManager()){
                // we don't need transaction lifeCycle for read since we are not commiting anything into DataBase
                Student s2=em.find(Student.class,5);
                System.out.println(s2);
            }catch(RuntimeException e) {
                System.out.println("Error occurred: " + e.getMessage());
            }
            // update and delete
            try(EntityManager em= emf.createEntityManager()){
                em.getTransaction().begin();
                // update: if we use merge() and the record isn't present then the data will be inserted
                Student s=em.find(Student.class,5);
                s.setsId(5);
                s.setAge(53);
                s.setsName("Rahim");
                System.out.println("New record has been added");
                //delete
                Student s5=em.find(Student.class, 7);
                em.remove(s5);
                em.getTransaction().commit();


            }catch(RuntimeException e) {
                System.out.println("Error occurred: " + e.getMessage());
            }

        }
        catch(PersistenceException pe){
            System.out.println("Error Occurred: "+ pe.getMessage());
        }




    }
}

