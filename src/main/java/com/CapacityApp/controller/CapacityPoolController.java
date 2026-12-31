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

import com.CapacityApp.domain.CapacityPool;
import com.CapacityApp.dto.CapacityPoolDTO;
import com.CapacityApp.dto.CapacityPoolSearchDTO;
import com.CapacityApp.dto.CapacityPoolPageDTO;
import com.CapacityApp.service.CapacityPoolService;
import com.CapacityApp.dto.common.RequestDTO;
import com.CapacityApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/capacityPool")
@RestController
public class CapacityPoolController {

	private final static Logger logger = LoggerFactory.getLogger(CapacityPoolController.class);

	@Autowired
	CapacityPoolService capacityPoolService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CapacityPool> getAll() {

		List<CapacityPool> capacityPools = capacityPoolService.findAll();
		
		return capacityPools;	
	}

	@GetMapping(value = "/{capacityPoolId}")
	@ResponseBody
	public CapacityPoolDTO getCapacityPool(@PathVariable Integer capacityPoolId) {
		
		return (capacityPoolService.getCapacityPoolDTOById(capacityPoolId));
	}

 	@RequestMapping(value = "/addCapacityPool", method = RequestMethod.POST)
	public ResponseEntity<?> addCapacityPool(@RequestBody CapacityPoolDTO capacityPoolDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = capacityPoolService.addCapacityPool(capacityPoolDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/capacityPools")
	public ResponseEntity<CapacityPoolPageDTO> getCapacityPools(CapacityPoolSearchDTO capacityPoolSearchDTO) {
 
		return capacityPoolService.getCapacityPools(capacityPoolSearchDTO);
	}	

	@RequestMapping(value = "/updateCapacityPool", method = RequestMethod.POST)
	public ResponseEntity<?> updateCapacityPool(@RequestBody CapacityPoolDTO capacityPoolDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = capacityPoolService.updateCapacityPool(capacityPoolDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
