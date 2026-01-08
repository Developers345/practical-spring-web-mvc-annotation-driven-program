package com.rb.controller;

import com.rb.beans.BikeCriteria;
import com.rb.dto.BikeDto;
import com.rb.service.ManagedBikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

@Controller
public class BikeController {

    @Autowired
    private ManagedBikeService managedBikeService;

    @RequestMapping("/doSearchBikes.htm")
    public String doSerachBike(@ModelAttribute BikeCriteria bikeCriteria, ModelMap modelMap)
    {
        List<BikeDto> bikeDtos = managedBikeService.searchBikes(bikeCriteria);
        modelMap.addAttribute("bikes",bikeDtos);
        return "bikes";
    }

}
