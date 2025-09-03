package com.school.School.Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.school.School.Entity.schoolEntity;

@Repository
public class SchoolDao {
	@Autowired
	private SessionFactory sessionfactory;

	public boolean InsertData(String name, String email, String address, String phone, String city, String state,
			String fileName) {
		
		schoolEntity data=new schoolEntity(name,email,address,phone,city,state,fileName);
		
		try {
			Session sc = sessionfactory.openSession();
			Transaction Tx = sc.beginTransaction();
			sc.save(data);
			Tx.commit();
			sc.close();
			return true;
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
		
	}

	public List<schoolEntity> ShowDetails() {
		try {
			Session session = sessionfactory.openSession();
			List<schoolEntity> list = session.createQuery("From schoolEntity",schoolEntity.class).list();
			return list;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
