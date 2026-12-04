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

import com.CapacityApp.domain.CapacityAllocation;
import com.CapacityApp.dto.CapacityAllocationDTO;
import com.CapacityApp.dto.CapacityAllocationSearchDTO;
import com.CapacityApp.dto.CapacityAllocationPageDTO;
import com.CapacityApp.service.CapacityAllocationService;
import com.CapacityApp.dto.common.RequestDTO;
import com.CapacityApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/capacityAllocation")
@RestController
public class CapacityAllocationController {

	private final static Logger logger = LoggerFactory.getLogger(CapacityAllocationController.class);

	@Autowired
	CapacityAllocationService capacityAllocationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CapacityAllocation> getAll() {

		List<CapacityAllocation> capacityAllocations = capacityAllocationService.findAll();
		
		return capacityAllocations;	
	}

	@GetMapping(value = "/{capacityAllocationId}")
	@ResponseBody
	public CapacityAllocationDTO getCapacityAllocation(@PathVariable Integer capacityAllocationId) {
		
		return (capacityAllocationService.getCapacityAllocationDTOById(capacityAllocationId));
	}

 	@RequestMapping(value = "/addCapacityAllocation", method = RequestMethod.POST)
	public ResponseEntity<?> addCapacityAllocation(@RequestBody CapacityAllocationDTO capacityAllocationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = capacityAllocationService.addCapacityAllocation(capacityAllocationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/capacityAllocations")
	public ResponseEntity<CapacityAllocationPageDTO> getCapacityAllocations(CapacityAllocationSearchDTO capacityAllocationSearchDTO) {
 
		return capacityAllocationService.getCapacityAllocations(capacityAllocationSearchDTO);
	}	

	@RequestMapping(value = "/updateCapacityAllocation", method = RequestMethod.POST)
	public ResponseEntity<?> updateCapacityAllocation(@RequestBody CapacityAllocationDTO capacityAllocationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = capacityAllocationService.updateCapacityAllocation(capacityAllocationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
