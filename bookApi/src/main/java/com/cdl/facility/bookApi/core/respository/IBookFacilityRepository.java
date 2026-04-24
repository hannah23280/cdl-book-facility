package com.cdl.facility.bookApi.core.respository;

import com.cdl.facility.bookApi.core.respository.entity.FacilityBookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface IBookFacilityRepository extends JpaRepository<FacilityBookEntity, Long> {

    public boolean existsByFacilityAndBookEndDttmGreaterThanEqualAndBookStartDttmLessThanEqual(String facility, LocalDateTime bookStartDttm, LocalDateTime bookEndDttm);

    public List<FacilityBookEntity> findAllByUsername(String user);
}
