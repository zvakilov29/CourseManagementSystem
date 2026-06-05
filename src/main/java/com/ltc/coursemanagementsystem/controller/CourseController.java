package com.ltc.coursemanagementsystem.controller;


import com.ltc.coursemanagementsystem.dto.ApiResponseDto;
import com.ltc.coursemanagementsystem.dto.CourseRequestDto;
import com.ltc.coursemanagementsystem.dto.CourseResponseDto;
import com.ltc.coursemanagementsystem.model.CourseEntity;
import com.ltc.coursemanagementsystem.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/courses") // localhost:9090/api/courses
@Tag(name = "Bu Course-a aid controllerdir")
public class CourseController {

    private final CourseService  courseService;


    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }


    @PostMapping("/create") // localhost:9090/api/courses/create
    @Tag(name = "CREATE")
    @Operation(method = "200",description = "Bu istifadechini yaradir",summary = "Istifadechi yarananda 200 qaytaracaq")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "1900",description = "Istifadechi yaranir"),
            @ApiResponse(responseCode = "400" , description = "Xeta olarsa 400 atacaq")
    })
    public ResponseEntity<ApiResponseDto<CourseResponseDto>> post(@Valid @RequestBody CourseRequestDto courseRequestDto ) {
      CourseResponseDto courseResponseDto = courseService.create(courseRequestDto);
      ApiResponseDto api  = new ApiResponseDto("Ugurla datalariniz yarandi",courseResponseDto);

      return ResponseEntity.status(HttpStatus.CREATED).body(api);

    }

    /*
    content-Type Json

    {
    name : "Zekeriyya"
    description : "lajsbdjlkasd"

    }
     */


    @GetMapping("/get") // localhost:9090/api/courses/?id=1
    public ResponseEntity<ApiResponseDto<CourseResponseDto>> getCourseById(@RequestParam Long id ){
       CourseResponseDto courseResponseDto = courseService.findById(id);
       ApiResponseDto apiResponseDto = new ApiResponseDto("Ugurla Id " + id + " Icra edildi",courseResponseDto);
       return ResponseEntity.status(HttpStatus.OK).body(apiResponseDto);
    }

    @GetMapping("/{id}") // localhost:9090/api/courses/id
    public ResponseEntity<CourseResponseDto> findById(@PathVariable Long id ){
        CourseResponseDto courseResponseDto = courseService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(courseResponseDto);
    }


    @GetMapping("/getAll")
    public ResponseEntity<Page<CourseResponseDto>> getAll(@ParameterObject @PageableDefault(
            page = 0 , size = 10 , sort = "id" , direction = Sort.Direction.ASC
    ) Pageable pageable) {

        Page<CourseResponseDto> getAll = courseService.getAll(pageable);

        return ResponseEntity.status(HttpStatus.OK).body(getAll);

    }


}



