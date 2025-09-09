package com.gst.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gst.dao.gstdao;
import com.gst.gstentity.entity;
@Service
public class gstservice {

	@Autowired
	gstdao d;
	public String gstPutAll(List<entity> g) {
		return d.gstPutAll(g);
	}
	public int gsthsn(int hsn) {
		// TODO Auto-generated method stub
		return d.gsthsn(hsn);
	}

}
