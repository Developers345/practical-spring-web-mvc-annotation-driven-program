package com.rb.service;

import com.rb.beans.BikeCriteria;
import com.rb.dto.BikeDto;
import com.rb.entities.Bike;
import com.rb.repositories.BikeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ManagedBikeService {

    @Autowired
    private BikeRepository bikeRepository;

    @Transactional
    public List<BikeDto> searchBikes(BikeCriteria bikeCriteria)
    {
        List<Bike> bikes = null;
        List<BikeDto> bikeDtos = null;
        bikes = bikeRepository.findByBikeName(bikeCriteria.getBikeName(), Sort.by("bikeName"));
        if(bikes != null)
        {
            bikeDtos = bikes.stream().map(entity->{
                BikeDto bikeDto  = new BikeDto();
                BeanUtils.copyProperties(entity,bikeDto);
                return bikeDto;
            }).collect(Collectors.toList());
        }
        return bikeDtos;
    }
}
