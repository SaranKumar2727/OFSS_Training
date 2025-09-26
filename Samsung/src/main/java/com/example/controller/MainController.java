package com.example.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.example.model.Device;
import com.example.model.Devices;

@RestController
public class MainController {
	
	@RequestMapping("/samsung")
	public Devices samsung()
	{
		ModelAndView mv=new ModelAndView("/samsung");
		Device d1=new Device(1,"Galaxy 22 Ultra","Smart Phone - 1");
		Device d2=new Device(2,"Galaxy 23 Ultra","Smart Phone - 1");
		Device d3=new Device(3,"Galaxy 24 Ultra","Smart Phone - 1");
		Device d4=new Device(4,"GalaxyBook 5","Laptop - 1");
		
		ArrayList<Device> myList=new ArrayList();
		myList.add(d1);
		myList.add(d2);
		myList.add(d3);
		myList.add(d4);
		Devices deviceList=new Devices(myList,"samsung");
		return deviceList;
	}
	

}
