package com.example.demo.Service;

import org.springframework.stereotype.Service;

@Service
public class CalsiService {

	
	public int add(int x,int y) {
		return x+y;
	}
	public int subtract(int x,int y) {
		return x-y;
	}
	public int multiplication(int x,int y) {
		return x*y;
	}
	public int division(int x,int y) {
		return x/y;
	}
	
}
