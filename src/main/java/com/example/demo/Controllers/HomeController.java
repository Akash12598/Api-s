package com.example.demo.Controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Student;
import com.example.demo.services.StudnetService;

@RestController
public class HomeController
{
	@Autowired
	StudnetService t1;
	
	@GetMapping("/one")
	public String one()
	{
		return ("HELLO WORLD");
	}

	@PostMapping("/SaveData")
	public String two(@RequestBody Student c1)
	{
		t1.register(c1);
		return "Registeration Successful";
	}
	
	@GetMapping("/show")
	public List<Student> three()
	{
		List<Student>l1=t1.showdata();
		return l1;
	}
	
	
	@DeleteMapping("/Delete/{id}")
	public String five(@PathVariable int id)
	{
		t1.delete(id);
		return "Recoed Deleted";
	}
	
	@GetMapping("/GetData/{id}")
	public Optional<Student> getdata(@PathVariable int id)
	{
		Optional<Student> k1=t1.singledata(id);
		return k1;
		
	}
	
	@PutMapping("/update/{id}")
	public Student updateData(@PathVariable int id,@RequestBody Student h1)
	{
		Student l1=t1.updateData(id);
		l1.setName(h1.getName());
		t1.register(l1);
		
		return l1;
	}
}
