package com.mkorg.rest_controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("/hi")
public class GreetRestController {
	
@GetMapping(value="/greet")	
public String greetMgrMsg() {
String msg = "Good Morning....!!!";
	return msg;
}
	
@GetMapping(value="/afternoon")	
public String greetAfnMsg() {
String msg = "Good afternoon....!!!";
	return msg;
}


@GetMapping(value="/evening")	
public String greetEveMsg() {
String msg = "Good evening....!!!";
	return msg;
}

@GetMapping(value="/wow")	
public String greetWowMsg() {
String msg = "Wow you have a wonderfull ....!!!";
	return msg;
}

@GetMapping(value="/thankyou")	
public String greetThnkMsg() {
String msg = "Thank you....!!!";
	return msg;
}

@GetMapping(value="/night")	
public String greetNitMsg() {
String msg = "Good Nignt....!!!";
	return msg;
}
	
	
}
