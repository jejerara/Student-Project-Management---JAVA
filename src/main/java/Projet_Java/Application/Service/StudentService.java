package Projet_Java.Application.Service;

import Projet_Java.Application.Model.Student;
import Projet_Java.Application.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {//Cette classe a été utilisée pour remplir la base de données d'etudiants afin d'avoir des etudiants a inscrire dans les binomes
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    /*public void createStudent(Student student){
        studentRepository.save(student);
    }

    public void deleteStudent(Long id){
        Student student=studentRepository.findById(id).orElse(null);
        studentRepository.delete(student);
    }*/
    //Ces fonctions ont été utiles pour créer des étudiants pour remplir notre base de données, et en supprimer si besoin
}
