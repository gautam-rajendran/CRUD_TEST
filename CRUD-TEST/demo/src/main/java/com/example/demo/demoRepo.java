package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.db.entitydb;

//import org.springframework.stereotype.Component;
//
//@Component
//public class demoRepo {
//	
//	String repomsg() {
//		return "Message from Repo";
//	}
//
//}

public interface demoRepo extends JpaRepository <entitydb,Integer>{
	
}
