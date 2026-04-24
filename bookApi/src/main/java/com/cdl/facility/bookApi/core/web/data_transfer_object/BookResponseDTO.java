package com.cdl.facility.bookApi.core.web.data_transfer_object;

import java.time.LocalDateTime;


public record BookResponseDTO(String user, String facility, LocalDateTime bookStartDttm, LocalDateTime bookEndDttm){}
