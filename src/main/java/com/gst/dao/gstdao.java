package com.gst.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.gst.gstentity.entity;
import com.gst.repository.gstRepo;

@Repository
public class gstdao {
@Autowired
gstRepo r;

public String gstPutAll(List<entity> g) {
	r.saveAll(g);
	return "Posted Successfully";
}

public int gsthsn(int hsn) {
	// TODO Auto-generated method stub
	return r.gsthsn(hsn);
}

}
