package com.cdl.facility.bookApi.core.respository.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "BOOK_TBL")

public class FacilityBookEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Long systemId;
    String username;
    LocalDateTime bookStartDttm;
    LocalDateTime bookEndDttm;
    String facility;

    public FacilityBookEntity() {}

    public FacilityBookEntity(Long systemId, String username, LocalDateTime bookStartDttm, LocalDateTime bookEndDttm, String facility) {
        this.systemId = systemId;
        this.username = username;
        this.bookStartDttm = bookStartDttm;
        this.bookEndDttm = bookEndDttm;
        this.facility = facility;
    }

    public Long getSystemId() {
        return systemId;
    }

    public void setSystemId(Long systemId) {
        this.systemId = systemId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDateTime getBookStartDttm() {
        return bookStartDttm;
    }

    public void setBookStartDttm(LocalDateTime bookStartDttm) {
        this.bookStartDttm = bookStartDttm;
    }

    public LocalDateTime getBookEndDttm() {
        return bookEndDttm;
    }

    public void setBookEndDttm(LocalDateTime bookEndDttm) {
        this.bookEndDttm = bookEndDttm;
    }

    public String getFacility() {
        return facility;
    }

    public void setFacility(String facility) {
        this.facility = facility;
    }
}
