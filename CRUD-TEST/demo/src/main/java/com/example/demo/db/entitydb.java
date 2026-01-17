package com.example.demo.db;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Data
@Table(name = "entitydb")
public class entitydb {
	@Id
	@GeneratedValue
	Integer ssid;
	String name;
	String city;
	boolean m_sts;
	

}
