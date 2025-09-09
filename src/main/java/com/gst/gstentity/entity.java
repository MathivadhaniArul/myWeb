package com.gst.gstentity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table
@Entity(name="gst")
public class entity {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private int id;
private int hsncode;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public int getHsncode() {
	return hsncode;
}
public void setHsncode(int hsncode) {
	this.hsncode = hsncode;
}
public float getPercentage() {
	return percentage;
}
public void setPercentage(float percentage) {
	this.percentage = percentage;
}
private float percentage;

}
