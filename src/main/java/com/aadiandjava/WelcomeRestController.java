package com.aadiandjava;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.management.RuntimeErrorException;

import java.util.ArrayList;
import java.util.Arrays;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController //This annotation is used to return api response in JSON format
//this annotation we need to write on top of the class where we are going create rest api
public class WelcomeRestController {

    private final Sbm3RestapiApplication sbm3RestapiApplication;

    WelcomeRestController(Sbm3RestapiApplication sbm3RestapiApplication) {
        this.sbm3RestapiApplication = sbm3RestapiApplication;
    }
	
//	1st API
//	provider-Eclipse App   //server
//	Consumer- Browser,Postman //client
	@GetMapping("/welcome")   //endpoint ..means it print on url
	public ResponseEntity<String> welcomeMSG()
	{
		String msg="Welcome We are Learning REST API";
		
//		return msg; //like that not return API
		return new ResponseEntity<String>(msg,HttpStatus.OK);  //it used to give specific response like ok , created like

	}
	
	@GetMapping("/names")
	public ResponseEntity< Map<Integer,String>> getNames()
	{
		Map<Integer, String> map=new HashMap<Integer, String>();
	    map.put(1, "Aadi");
	    map.put(2, "Shyam");
	    map.put(3,"Rohit");
	    
//	    return map;
		return new ResponseEntity< Map<Integer,String>>(map,HttpStatus.CREATED); //it used to give specific response like ok , created like

	}
	
////	@Pathvarivariable -to extract value from url
//	@GetMapping("/students/{id}")
//	public ResponseEntity<Student> getStudents (@PathVariable int id )
//	{		
//		
//		System.out.println(id);
//		
//		Student ss=null;
//		Student s1=new Student (1,"aadi","pune");
//		Student s2=new Student (2,"Hari","pune");
//		Student s3=new Student (3,"shyam","mumbai");
//
//		List<Student> students=Arrays.asList(s1,s2,s3);
//		
//		students=null;
//		if(students !=null)
//		{
//		
//		for(Student student : students) {
//		
//			if(student.getId()==id)
//		{
////			return student;
//			return new ResponseEntity<Student>(student,HttpStatus.OK); //it used to give specific response like ok , created like
//
//		}
//		}
//	    }
//		else
//		{
//			return new ResponseEntity<Student>(ss,HttpStatus.INTERNAL_SERVER_ERROR);
//
//		}
//		throw new RuntimeException("student not found with id:"+id);
//	}
	
	
	
	
	
//	using RequestParam
	
//    http://localhost:8080/student/1  ->PathVariable ...url  it use for maximum Records
//    http://localhost:8080/student?id=1 ->RequestParam....url  Minimum record it use   ...it also work read form value like registraction from like-----it learn in mvc

	
//	@GetMapping("/student")
//	public ResponseEntity<Student> getStudents (@RequestParam int id )
//	{		
//		
//		System.out.println(id);
//		
//		Student ss=null;
//		Student s1=new Student (1,"aadi","pune");
//		Student s2=new Student (2,"Hari","pune");
//		Student s3=new Student (3,"shyam","mumbai");
//
//		List<Student> students=Arrays.asList(s1,s2,s3);
//		
//		if(students !=null)
//		{
//		
//		for(Student student : students) {
//		
//			if(student.getId()==id)
//		{
////			return student;
//			return new ResponseEntity<Student>(student,HttpStatus.OK); //it used to give specific response like ok , created like
//
//		}
//		}
//	    }
//		else
//		{
//			return new ResponseEntity<Student>(ss,HttpStatus.INTERNAL_SERVER_ERROR);
//
//		}
//		throw new RuntimeException("student not found with id:"+id);
//	}
	
	
	
//	@RequestBody-it used to get JSON data and convert java object
	
//	@PostMapping("/save")
//	public ResponseEntity<String> saveStudent(@RequestBody Student student)
//	{
//		System.err.println(student);
//		
//		return new ResponseEntity<String>("Student Register success",HttpStatus.CREATED);
//	}

	
	
	
//	for multiple records
	
//	@PostMapping("/saveall")
//	public ResponseEntity<String> saveAllStudent(@RequestBody List<Student> students)
//	{
//		for(Student student: students) {
//		System.err.println(student);
//		}
//		return new ResponseEntity<String>("Student Register success",HttpStatus.CREATED);
//	}
		
	
	
	
	
//	@GetMapping("/getall")
//	public ResponseEntity<List<Student>> getAllStudent()
//	{
//		List<Student> list=new ArrayList<Student>();
//		list.add(new Student(1,"Ram","Pune"));
//		list.add(new Student(2,"aakash","Mumbai"));
//		list.add(new Student(3,"amar","Pune"));
//
//		return new ResponseEntity<List<Student>>(list,HttpStatus.OK);
//	}
}
