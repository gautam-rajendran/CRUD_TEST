package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.db.entitydb;

import java.util.List;

@RestController
@RequestMapping("/api/v1/mypage")
public class demoController {
	@Autowired
	private demoService demoservice;

	//request param
	@GetMapping()
	ResponseEntity<entitydb> nameid(@RequestParam() Integer id) {
		try {
			entitydb createEntitydb = demoservice.getinfobyid(id);
			return new ResponseEntity<>(createEntitydb, HttpStatus.OK);
		}catch (RuntimeException re){
			System.out.println(id+" Not Found");
			return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);

		}
	}

	//below we pass list data type so we will get the all list of data from DB.!
    @GetMapping("/Data")
	ResponseEntity<List<entitydb>> getData(){
		return new ResponseEntity<List<entitydb>>(demoservice.getData(),HttpStatus.OK);
	}
	
	//RequestBody for security (password) while creating (postMapping)
	@PostMapping("/create")
	ResponseEntity<entitydb> accCrate(@RequestBody entitydb data) {
		return new ResponseEntity<>(demoservice.createdb(data),HttpStatus.CREATED);
	}

	@PutMapping
	ResponseEntity<entitydb> updateInfo(@RequestBody entitydb data){
		return new ResponseEntity<>(demoservice.updatedb(data),HttpStatus.OK);
	}

	@DeleteMapping("{id}")
	void removeInfo(@PathVariable int id){
		demoservice.deleteInfobyId(id);
	}
	

}
