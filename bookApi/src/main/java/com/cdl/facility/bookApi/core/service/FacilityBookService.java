package com.cdl.facility.bookApi.core.service;

import com.cdl.facility.bookApi.core.respository.IBookFacilityRepository;
import com.cdl.facility.bookApi.core.respository.entity.FacilityBookEntity;
import com.cdl.facility.bookApi.core.web.data_transfer_object.BookRequestDTO;
import com.cdl.facility.bookApi.core.web.data_transfer_object.BookResponseDTO;
import com.cdl.facility.bookApi.exception.InvalidBookParameterException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FacilityBookService {


    IBookFacilityRepository repository;

    public FacilityBookService(IBookFacilityRepository repository){
        this.repository = repository;
    }

    @Transactional
    public void book(BookRequestDTO bookRequestDTO) {

       this.validate(bookRequestDTO);
       var facilityBookEntity = this.transformToEntity(bookRequestDTO, new FacilityBookEntity());

        synchronized (this){ //handle race condition
            boolean existOverlap =
                    this.repository.existsByFacilityAndBookEndDttmGreaterThanEqualAndBookStartDttmLessThanEqual(
                            bookRequestDTO.facility(),bookRequestDTO.bookStartDttm(),bookRequestDTO.bookEndDttm());
            if(existOverlap)
                throw new InvalidBookParameterException("Booked Facility cannot overlap with existing booking");

            this.repository.save(facilityBookEntity);
        }
    }

    private void validate(BookRequestDTO bookRequestDTO) {
        var user = bookRequestDTO.username();
        var bookStartDttm = bookRequestDTO.bookStartDttm();
        var bookEndDttm = bookRequestDTO.bookEndDttm();
        var facility = bookRequestDTO.facility();

        if(ObjectUtils.isEmpty(bookStartDttm)||
                ObjectUtils.isEmpty(bookEndDttm) ||
                ObjectUtils.isEmpty(facility) ||
                ObjectUtils.isEmpty(user))
        {
            throw new InvalidBookParameterException("Username, Facility, Book Start Datetime, Book Start End time must be provided");
        }


        if(bookStartDttm.isBefore(LocalDateTime.now().withSecond(0).withNano(0)) )
            throw new InvalidBookParameterException("Booking must be later than or equal to current datetime");


        var duration = Duration.between(bookStartDttm,bookEndDttm).toMinutes();
        if(duration<0 || duration > 120)
            throw new InvalidBookParameterException("Book Start Time must be earlier than Book End Time and the duration cannot exceed 2hrs");



    }

    @Transactional(readOnly = true)
    public List<BookResponseDTO> retrieveBooks(String username) {
        this.validateBookRetrieval(username);
        var bookedFacilities =  this.repository.findAllByUsername(username);
        return bookedFacilities.stream().map(this::transformToDto).toList();
    }

    public void validateBookRetrieval(String user){
        if(ObjectUtils.isEmpty(user))
            throw new InvalidBookParameterException("Username must be provided");

    }


    private FacilityBookEntity transformToEntity(BookRequestDTO dto, FacilityBookEntity entity) {
        entity.setUsername(dto.username());
        entity.setFacility(dto.facility());
        entity.setBookStartDttm(dto.bookStartDttm());
        entity.setBookEndDttm(dto.bookEndDttm());
        return entity;
    }

    private BookResponseDTO transformToDto(FacilityBookEntity entity) {
        return new BookResponseDTO(entity.getUsername(),entity.getFacility(), entity.getBookStartDttm(), entity.getBookEndDttm());

    }


}
