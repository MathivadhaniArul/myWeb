package com.gst.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gst.gstentity.entity;
import com.gst.service.gstservice;

@RestController
public class gstcontroller {
	
	@Autowired
	gstservice s;
	@PutMapping(value="/putALL")
	public String gstPutAll(@RequestBody List<entity> g ) {
		return s.gstPutAll(g);
	}
	@GetMapping(value="/get/{hsn}")
	public int gsthsn(@PathVariable int hsn ) {
		return s.gsthsn(hsn);
	}
}
