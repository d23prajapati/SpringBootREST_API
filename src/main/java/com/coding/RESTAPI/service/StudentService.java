package com.coding.RESTAPI.service;

import com.coding.RESTAPI.dto.AddStudentRequestDto;
import com.coding.RESTAPI.dto.StudentDto;
import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto updateStudentRequestDto);

    StudentDto partialUpdateStudent(Long id, Map<String, Object> updates);
}
