package com.jsp.responseExcp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.responseExcp.service.collegeserviceimp;

@RestController
public class Collegerepo {
	@Autowired
	private collegeserviceimp service;
	

}
