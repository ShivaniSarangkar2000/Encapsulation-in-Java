package Controller;


import IPLEntity.Student;
import service.StudentService;

public class StudentController {

	public static void main(String[] args) {
		StudentService stdservice = new StudentService();
		Student obj = stdservice.getOneStudent(13, "Shivani", 100);
		
		System.out.println(obj);
	}

}
