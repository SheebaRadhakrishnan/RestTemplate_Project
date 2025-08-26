package com.example.RestTemplateProject.Service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RestService {

	@Autowired
	private RestTemplate restTemplate;
	
	
	//get All data
	public String getData()
	{
		String url = "https://jsonplaceholder.typicode.com/posts";
		String response = restTemplate.getForObject(url,String.class);
	 	return response;
	}
	
	
	//post the data 
	public String postData(Map<String, Object> userDataList)
	{
		String url = "https://jsonplaceholder.typicode.com/posts";
		return restTemplate.postForObject(url, userDataList, String.class);
	}
	
	
	public void deleteData(int Id)
	{
		String url = "https://jsonplaceholder.typicode.com/posts";
		 restTemplate.delete(url, Id);
	}
	
	
	
	
}
