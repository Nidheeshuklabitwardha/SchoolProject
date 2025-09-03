package com.school.School.Controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.school.School.Entity.schoolEntity;
import com.school.School.Service.SchoolService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController

public class SchoolController {

	@Autowired
	private SchoolService schoolservice;

	@PostMapping(value = "/Insert", consumes = { "multipart/form-data" })
	public String insertData(@RequestParam("Name") String Name, @RequestParam("Email") String Email,
			@RequestParam("Address") String Address, @RequestParam("Phone") String Phone,
			@RequestParam("City") String City, @RequestParam("State") String State,
			@RequestParam("Image") MultipartFile imageFile) {
		try {

			String folder = System.getProperty("user.dir") + "/schoolImages/";
			Files.createDirectories(Paths.get(folder));

			String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
			Path imagePath = Paths.get(folder + fileName);
			Files.write(imagePath, imageFile.getBytes());

			boolean ack = schoolservice.InsertData(Name, Email, Address, Phone, City, State, fileName);
			return ack ? "Data Inserted" : "Data Not Inserted";

		} catch (IOException e) {
			e.printStackTrace();
			return "Failed to upload image: " + e.getMessage();
		}
	}
	
	@GetMapping("ShowDetails")
	public List<schoolEntity> ShowDetails(){
		
		List<schoolEntity> list=schoolservice.ShowDetails();
		return list;
		
	}
}
