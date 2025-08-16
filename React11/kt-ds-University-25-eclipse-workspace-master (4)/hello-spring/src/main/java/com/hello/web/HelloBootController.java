package com.hello.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloBootController {
	
	private static Logger LOGGER = LoggerFactory.getLogger(HelloBootController.class);
	
	public HelloBootController() {
		LOGGER.info("Hello Boot Controller Instance.");
	}

	@GetMapping("/")
	public String viewHomePage() {
//		return "forward:/board/list";
		return "redirect:/board/list";
	}
	
//	@GetMapping("/hello")
//	public ResponseEntity<String> hello() {
//		return new ResponseEntity<>("Hello Boot Controller123", HttpStatus.OK);
//	}
	
	@GetMapping("/hello")
	public String hello(Model model) {
		// View 에 Model을 추가해보자!
		model.addAttribute("app_name", "Hello Boot!");
//		model.addAttribute("app_name2", "Hello Boot!");
//		model.addAttribute("app_name3", "Hello Boot!");
//		model.addAttribute("app_name4", "Hello Boot!");
//		model.addAttribute("app_name5", "Hello Boot!");
//		model.addAttribute("app_name6", "Hello Boot!");
//		model.addAttribute("app_name7", "Hello Boot!");
//		model.addAttribute("app_name8", "Hello Boot!");
//		model.addAttribute("array", new int[] {1, 2, 3});
//		model.addAttribute("list", List.of(1,2 ,3 , 4));
		
		return "helloboot";
	}
	
}






