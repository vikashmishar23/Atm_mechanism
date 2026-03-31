package com.atm.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Atm_machine {
	
	
	@Id
    private Long id = 1L;

    private int note2000;
    private int note500;
    private int note200;
    private int note100;
    private int note50;
    private int note20;
    private int note10;
	
    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public int getNote2000() {
		return note2000;
	}
	public void setNote2000(int note2000) {
		this.note2000 = note2000;
	}
	public int getNote500() {
		return note500;
	}
	public void setNote500(int note500) {
		this.note500 = note500;
	}
	public int getNote200() {
		return note200;
	}
	public void setNote200(int note200) {
		this.note200 = note200;
	}
	public int getNote100() {
		return note100;
	}
	public void setNote100(int note100) {
		this.note100 = note100;
	}
	public int getNote50() {
		return note50;
	}
	public void setNote50(int note50) {
		this.note50 = note50;
	}
	public int getNote20() {
		return note20;
	}
	public void setNote20(int note20) {
		this.note20 = note20;
	}
	public int getNote10() {
		return note10;
	}
	public void setNote10(int note10) {
		this.note10 = note10;
	}
		

}
