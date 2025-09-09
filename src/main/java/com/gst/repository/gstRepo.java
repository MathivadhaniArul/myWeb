package com.gst.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.gst.gstentity.entity;



public interface gstRepo extends JpaRepository<entity, Integer>{

	@Query (value="select percentage from gst where hsncode=?;",nativeQuery=true)
	public int gsthsn(int hsn);

}
