package com.example.demo.services;

import java.util.List;
import java.util.Optional;

import com.example.demo.Model.Student;

public interface StudnetService
{
	
	public void register(Student s1);
	
	public List<Student> showdata();

	public void delete(int id);
	
	public Optional<Student> singledata(int id);
	
	public Student updateData(int id);
}
