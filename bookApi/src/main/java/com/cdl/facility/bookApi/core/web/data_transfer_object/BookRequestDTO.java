package com.cdl.facility.bookApi.core.web.data_transfer_object;

import java.time.LocalDateTime;


public record BookRequestDTO (String username, String facility, LocalDateTime bookStartDttm, LocalDateTime bookEndDttm){}
