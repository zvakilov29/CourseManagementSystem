package com.ltc.coursemanagementsystem.service;

import com.ltc.coursemanagementsystem.dto.CourseRequestDto;
import com.ltc.coursemanagementsystem.dto.CourseResponseDto;
import com.ltc.coursemanagementsystem.exception.CourseNotFoundException;
import com.ltc.coursemanagementsystem.model.CourseEntity;
import com.ltc.coursemanagementsystem.repo.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
//@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }


    public CourseResponseDto create ( CourseRequestDto courseRequestDto) {

        /*
        id : null <- request <- auto increment -> 1
        name : null <- request -> Zekeriyya
        others : null ->
         */

        CourseEntity courseEntity = new CourseEntity();
        courseEntity.setName(courseRequestDto.getName());
        courseEntity.setDescription(courseRequestDto.getDescription());
        courseEntity.setAddress(courseRequestDto.getAddress());
        courseEntity.setPhone(courseRequestDto.getPhone());
        courseEntity.setEmail(courseRequestDto.getEmail());

        /*
        courseentity ->
        id : 1
        name : Zekeriyya
        digerleri ---
         */

        CourseEntity saved = courseRepository.save(courseEntity);

        /*
        response ->
        id : 1 -> repodan -> responsedto
        name : -> repodan -> response
        description : -> repodan - > response
         */

        CourseResponseDto courseResponseDto = new CourseResponseDto();

        courseResponseDto.setId(saved.getId());
        courseResponseDto.setName(saved.getName());
        courseResponseDto.setDescription(saved.getDescription());

        return courseResponseDto;
    }

    public CourseResponseDto findById (Long id )  {
        CourseEntity existData = courseRepository.findById(id).orElseThrow(()->
                new CourseNotFoundException("Bele bir istifadechi yoxdur"));

        CourseResponseDto courseResponseDto = new CourseResponseDto();
        courseResponseDto.setId(existData.getId());
        courseResponseDto.setName(existData.getName());
        courseResponseDto.setDescription(existData.getDescription());

        return courseResponseDto;

    }


    public Page<CourseResponseDto> getAll (Pageable pageable) {
        return courseRepository.findAll(pageable)
                .map(m -> {
                        CourseResponseDto response = new CourseResponseDto();
                        response.setId(m.getId());
                        response.setName(m.getName());
                        response.setDescription(m.getDescription());
                        return response;
                });
    }









    public CourseResponseDto updateById (Long id, CourseRequestDto courseRequestDto) {

        /*
        id : 1 <- request id 1 name = Nurlan -> update -> name = Mehemmed
         */

        CourseEntity found = courseRepository.findById(id).orElseThrow(()-> new CourseNotFoundException("Bele bir istifadechi yoxdur"));

        found.setName(courseRequestDto.getName());
        found.setDescription(courseRequestDto.getDescription());
        found.setAddress(courseRequestDto.getAddress());
        found.setPhone(courseRequestDto.getPhone());
        found.setEmail(courseRequestDto.getEmail());

        CourseEntity saved = courseRepository.save(found);// id 1 = Mehemmed

        CourseResponseDto courseResponseDto = new CourseResponseDto();
        courseResponseDto.setId(saved.getId());
        courseResponseDto.setName(saved.getName());
        courseResponseDto.setDescription(saved.getDescription());

        return courseResponseDto;

    }


    void deleteById (Long id)  {
        if (!courseRepository.existsById(id)){
            throw new RuntimeException("Bele bir istifadechi yoxdur");
        }
        courseRepository.deleteById(id);
    }



}
