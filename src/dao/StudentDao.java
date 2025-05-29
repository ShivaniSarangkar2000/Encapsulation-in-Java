package dao;

import IPLEntity.Student;

public class StudentDao {
	public Student getOneStudent(int i,String string,int j) {
		System.out.println("In dao method of student");
		Student p_obj = new Student(i, string, j);
		p_obj.setRoll(i);
		p_obj.setName(string);
		p_obj.setMarks(j);
		
		return p_obj;
		
		
	}

	}
	

