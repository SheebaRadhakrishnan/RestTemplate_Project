package com.example.RestTemplateProject.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.RestTemplateProject.Service.RestService;

@RestController
public class RestTemplateController {

@Autowired
private RestService restService;


@GetMapping("/getData")
public String getData()
{
	return restService.getData();
}

@PostMapping("/post")
public String post(@RequestBody Map<String,Object> userDataList )
{
	return restService.postData(userDataList);
	
}
@DeleteMapping("/delete")
public String delete(@PathVariable int Id)
{
	String message = "Deleted";
	return message;
	
}
}