package com.ccsw.tutorialrental.rental;


import com.ccsw.tutorialrental.rental.model.Rental;
import com.ccsw.tutorialrental.rental.model.RentalDto;
import com.ccsw.tutorialrental.rental.model.RentalSearchDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface RentalService {

    List<Rental> findAll();

    Page<Rental> findPage(RentalSearchDto rentalSearchDto);

    void save(Long id, RentalDto rentalDto) throws Exception;

    void delete(Long id) throws Exception;
}
