package pl.lodz.p.edu.springbootjsp_2026.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.lodz.p.edu.springbootjsp_2026.model.Account;
import pl.lodz.p.edu.springbootjsp_2026.model.Address;
import pl.lodz.p.edu.springbootjsp_2026.model.Student;
import pl.lodz.p.edu.springbootjsp_2026.model.Team;
import pl.lodz.p.edu.springbootjsp_2026.repository.AddressRepository;
import pl.lodz.p.edu.springbootjsp_2026.repository.StudentRepository;
import java.util.*;

@RestController
@RequestMapping("/students")
public class StudentRESTController {
    private StudentRepository studentRepository;
    private AddressRepository addressRepository;

    @Autowired
    public StudentRESTController(StudentRepository studentRepository, AddressRepository addressRepository) {
        this.studentRepository = studentRepository;
        this.addressRepository = addressRepository;
    }

    @GetMapping
    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Student> findStudent(@PathVariable long id){
        return studentRepository.findById(id);
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        if(student.getAddress().getId() <= 0){
            addressRepository.save(student.getAddress());
        }
        studentRepository.save(student);
        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllStudents() {
        studentRepository.deleteAll();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Student> deleteStudent(@PathVariable long id) {
        Optional<Student> student = studentRepository.findById(id);
        if(student.isEmpty()){
            System.out.println("Student not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        studentRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping
    public ResponseEntity<Void> replaceStudentCollection(@RequestBody List<Student> students) {
        studentRepository.deleteAll();
        studentRepository.saveAll(students);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student,
                                                 @PathVariable long id) {

        Optional<Student> optionalStudent = studentRepository.findById(id);

        if (optionalStudent.isPresent()) {
            Student existingStudent = optionalStudent.get();

            existingStudent.setFirstName(student.getFirstName());
            existingStudent.setLastName(student.getLastName());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setPhone(student.getPhone());
            existingStudent.setAddress(student.getAddress());
            existingStudent.setAccount(student.getAccount());
            existingStudent.setTeamList(student.getTeamList());

            studentRepository.save(existingStudent);

            return new ResponseEntity<>(existingStudent, HttpStatus.OK);
        } else {
            studentRepository.save(student);
            return new ResponseEntity<>(student, HttpStatus.CREATED);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Student> updatePartOfStudent(@RequestBody Map<String, Object> updates, @PathVariable long id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if(optionalStudent.isEmpty()){
            System.out.println("Student not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Student existingStudent = optionalStudent.get();
        partialUpdate(existingStudent,updates);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    private void partialUpdate(Student student, Map<String, Object> updates) {
        if(updates.containsKey("firstName")) {
            student.setFirstName((String) updates.get("firstName"));
        }
        if(updates.containsKey("lastName")) {
            student.setLastName((String) updates.get("lastName"));
        }
        if(updates.containsKey("email")) {
            student.setEmail((String) updates.get("email"));
        }
        if(updates.containsKey("phone")) {
            student.setPhone((String) updates.get("phone"));
        }
        if(updates.containsKey("address")){
            student.setAddress((Address) updates.get("address"));
        }
        if(updates.containsKey("account")){
            student.setAccount((Account) updates.get("account"));
        }
        if(updates.containsKey("teamList")){
            student.setTeamList((List<Team>) updates.get("teamList"));
        }
        studentRepository.save(student);
    }
}
