package service;

import IPLEntity.Student;
import dao.StudentDao;

public class StudentService {
	StudentDao dao = null;

public Student getOneStudent(int i,String string,int j) {

	System.out.println("In service method");
dao = new StudentDao();
Student obj = dao.getOneStudent(i, string, j);
return obj;

}
}