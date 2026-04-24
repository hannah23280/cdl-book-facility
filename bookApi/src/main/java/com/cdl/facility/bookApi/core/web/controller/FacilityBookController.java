package com.cdl.facility.bookApi.core.web.controller;

import com.cdl.facility.bookApi.core.service.FacilityBookService;
import com.cdl.facility.bookApi.core.web.data_transfer_object.BookRequestDTO;
import com.cdl.facility.bookApi.core.web.data_transfer_object.BookResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/facility/book")
public class FacilityBookController {


    FacilityBookService facilityService;

    FacilityBookController(FacilityBookService facilityService){
        this.facilityService = facilityService;
    }


    @PostMapping
    public ResponseEntity<Void> bookFacility(@RequestBody BookRequestDTO bookRequestDTO){
         this.facilityService.book(bookRequestDTO);
         return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("user/{username}")
    public ResponseEntity<List<BookResponseDTO>> bookFacility(@PathVariable String username){
        var bookResponseDTOs = this.facilityService.retrieveBooks(username);
        return  ResponseEntity.ok(bookResponseDTOs);
    }

    @ExceptionHandler
    public ResponseEntity<String> handleException(RuntimeException re){
        return ResponseEntity.badRequest().body(re.getMessage());
    }
}
