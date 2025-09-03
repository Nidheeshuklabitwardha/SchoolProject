package com.school.School.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.School.Dao.SchoolDao;
import com.school.School.Entity.schoolEntity;

@Service
public class SchoolService {
	@Autowired
	private SchoolDao schooldao;

	public boolean InsertData(String name, String email, String address, String phone, String city, String state,
			String fileName) {
		
		return schooldao.InsertData(name, email, address, phone, city, state, fileName);
	}

	public List<schoolEntity> ShowDetails() {
		// TODO Auto-generated method stub
		return schooldao.ShowDetails();
	}

}
