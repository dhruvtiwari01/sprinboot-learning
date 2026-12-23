package com.example.demo;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.Studentrepo;
@Service
public class StudentService {
	private Studentrepo studentrepo;
	public StudentService(Studentrepo studentrepo){
		this.studentrepo = studentrepo;

	}
	public Student createstudent(Student studentreq){
		
		Student studentresp = studentrepo.save(studentreq);
		
		return studentresp;



	}
    public Student getstudent(Long id) {
		Optional<Student> studentresp = studentrepo.findById(id);

        
        if(studentresp.isPresent()){
			return studentresp.get();

		}
		return null;

	}
    public Student updateStudent(Long id,Student studentreq) {
		  Optional< Student> existingStudent = studentrepo.findById(id);
        if(existingStudent.isEmpty()){
            return null;
        }
     
		 Student StudenttoSave = existingStudent.get();
		 StudenttoSave.setName(studentreq.getName());
    StudenttoSave.setAge(studentreq.getAge());
    StudenttoSave.setSubj(studentreq.getSubj());
    return studentrepo.save(StudenttoSave);

	 }
	 public Boolean deleteStudent(Long id){
		Boolean isStudent = studentrepo.existsById(id);
		if(!isStudent) return false;
		studentrepo.deleteById(id);
		return true;

	 }
}


