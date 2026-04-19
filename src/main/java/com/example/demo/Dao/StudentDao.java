package com.example.demo.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Student;
import com.example.demo.Repository.StudentRepo;
import com.example.demo.services.StudnetService;

@Service
public class StudentDao implements StudnetService
{
	@Autowired
	StudentRepo p1;

	@Override
	public void register(Student s1)
	{

		p1.save(s1);
	}

	@Override
	public List<Student> showdata()
	{
		
		return p1.findAll();
	}

	@Override
	public void delete(int id)
	{
	p1.deleteById(id);
		
	}

	@Override
	public Optional<Student> singledata(int id)
	{
		// TODO Auto-generated method stub
		return p1.findById(id);
	}

	@Override
	public Student updateData(int id) {
		
		return p1.getById(id);
	}

}
