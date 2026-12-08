package hu.mik.pte.prog5.zh.mapper;

import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class mapperConfig {

    @Bean
    public ModelMapper modelMapper(){
        ModelMapper asd = new ModelMapper();
        asd.typeMap(SaveStudentDTO.class, Student.class)
                .addMappings( mapping
                        -> mapping.skip(Student::setId));
        asd.typeMap(SaveCourseDTO.class, Course.class)
                .addMappings( mapping
                        -> mapping.skip(Course::setId));
        return asd;
    }
}
