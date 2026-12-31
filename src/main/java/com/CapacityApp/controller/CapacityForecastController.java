package com.CapacityApp.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.CapacityApp.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.CapacityApp.domain.CapacityForecast;
import com.CapacityApp.dto.CapacityForecastDTO;
import com.CapacityApp.dto.CapacityForecastSearchDTO;
import com.CapacityApp.dto.CapacityForecastPageDTO;
import com.CapacityApp.service.CapacityForecastService;
import com.CapacityApp.dto.common.RequestDTO;
import com.CapacityApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/capacityForecast")
@RestController
public class CapacityForecastController {

	private final static Logger logger = LoggerFactory.getLogger(CapacityForecastController.class);

	@Autowired
	CapacityForecastService capacityForecastService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CapacityForecast> getAll() {

		List<CapacityForecast> capacityForecasts = capacityForecastService.findAll();
		
		return capacityForecasts;	
	}

	@GetMapping(value = "/{capacityForecastId}")
	@ResponseBody
	public CapacityForecastDTO getCapacityForecast(@PathVariable Integer capacityForecastId) {
		
		return (capacityForecastService.getCapacityForecastDTOById(capacityForecastId));
	}

 	@RequestMapping(value = "/addCapacityForecast", method = RequestMethod.POST)
	public ResponseEntity<?> addCapacityForecast(@RequestBody CapacityForecastDTO capacityForecastDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = capacityForecastService.addCapacityForecast(capacityForecastDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/capacityForecasts")
	public ResponseEntity<CapacityForecastPageDTO> getCapacityForecasts(CapacityForecastSearchDTO capacityForecastSearchDTO) {
 
		return capacityForecastService.getCapacityForecasts(capacityForecastSearchDTO);
	}	

	@RequestMapping(value = "/updateCapacityForecast", method = RequestMethod.POST)
	public ResponseEntity<?> updateCapacityForecast(@RequestBody CapacityForecastDTO capacityForecastDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = capacityForecastService.updateCapacityForecast(capacityForecastDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
