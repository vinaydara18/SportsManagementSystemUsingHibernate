package com.codegnan;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.codegnan.entity.Player;

public class App {
	public static void main(String[] args) {

		StandardServiceRegistry registry = null;
		SessionFactory sessionFactory = null;

		try {
			registry = new StandardServiceRegistryBuilder()
					.configure("hibernate.cfg.xml")
					.build();

			Metadata metadata = new MetadataSources(registry)
					.getMetadataBuilder()
					.build();

			sessionFactory = metadata.getSessionFactoryBuilder().build();

			try (Session session = sessionFactory.openSession()) {
				Transaction tx = session.beginTransaction();

				Player p1 = new Player();
				p1.setId(101);
				p1.setName("Virat");
				p1.setAge(33);
				p1.setSport("Cricket");
				p1.setSalary(90000);

				session.persist(p1);

				tx.commit();
				System.out.println("Record Inserted Successfully!");
				System.out.println(p1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (sessionFactory != null) sessionFactory.close();
			if (registry != null) StandardServiceRegistryBuilder.destroy(registry);
		}
	}
}
