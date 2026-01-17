package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.db.entitydb;

import java.util.List;

@Service
public class demoService {
	
	@Autowired
	private demoRepo demorepo;
	
	public entitydb createdb(entitydb data) {
		
		return demorepo.save(data);
	}
	
	public entitydb getinfobyid(Integer id) {
		return demorepo.findById(id).orElseThrow(()-> new RuntimeException("Id not found"));
	}

	public List<entitydb> getData(){
		return demorepo.findAll();
	}

	public entitydb updatedb(entitydb data) {
		return demorepo.save(data);
	}

	public void deleteInfobyId(int id){
		 demorepo.delete(getinfobyid(id));
	}

	public void deleteinfo(entitydb data){
		demorepo.delete(data);
	}

}	
