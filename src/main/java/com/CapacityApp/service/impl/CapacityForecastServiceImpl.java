package com.CapacityApp.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.CapacityApp.dao.GenericDAO;
import com.CapacityApp.service.GenericService;
import com.CapacityApp.service.impl.GenericServiceImpl;
import com.CapacityApp.dao.CapacityForecastDAO;
import com.CapacityApp.domain.CapacityForecast;
import com.CapacityApp.dto.CapacityForecastDTO;
import com.CapacityApp.dto.CapacityForecastSearchDTO;
import com.CapacityApp.dto.CapacityForecastPageDTO;
import com.CapacityApp.dto.CapacityForecastConvertCriteriaDTO;
import com.CapacityApp.dto.common.RequestDTO;
import com.CapacityApp.dto.common.ResultDTO;
import com.CapacityApp.service.CapacityForecastService;
import com.CapacityApp.util.ControllerUtils;


@Service
public class CapacityForecastServiceImpl extends GenericServiceImpl<CapacityForecast, Integer> implements CapacityForecastService {

    private final static Logger logger = LoggerFactory.getLogger(CapacityForecastServiceImpl.class);

	@Autowired
	CapacityForecastDAO capacityForecastDao;

	

	@Override
	public GenericDAO<CapacityForecast, Integer> getDAO() {
		return (GenericDAO<CapacityForecast, Integer>) capacityForecastDao;
	}
	
	public List<CapacityForecast> findAll () {
		List<CapacityForecast> capacityForecasts = capacityForecastDao.findAll();
		
		return capacityForecasts;	
		
	}

	public ResultDTO addCapacityForecast(CapacityForecastDTO capacityForecastDTO, RequestDTO requestDTO) {

		CapacityForecast capacityForecast = new CapacityForecast();

		capacityForecast.setCapacityForecastId(capacityForecastDTO.getCapacityForecastId());

		capacityForecast.setCapacityPoolId(capacityForecastDTO.getCapacityPoolId());

		capacityForecast.setForecastDate(capacityForecastDTO.getForecastDate());

		capacityForecast.setProjectedUsage(capacityForecastDTO.getProjectedUsage());

		capacityForecast.setProjectedAvailable(capacityForecastDTO.getProjectedAvailable());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		capacityForecast = capacityForecastDao.save(capacityForecast);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CapacityForecast> getAllCapacityForecasts(Pageable pageable) {
		return capacityForecastDao.findAll(pageable);
	}

	public Page<CapacityForecast> getAllCapacityForecasts(Specification<CapacityForecast> spec, Pageable pageable) {
		return capacityForecastDao.findAll(spec, pageable);
	}

	public ResponseEntity<CapacityForecastPageDTO> getCapacityForecasts(CapacityForecastSearchDTO capacityForecastSearchDTO) {
	
			Integer capacityForecastId = capacityForecastSearchDTO.getCapacityForecastId(); 
 			Integer capacityPoolId = capacityForecastSearchDTO.getCapacityPoolId(); 
 			Date forecastDate = capacityForecastSearchDTO.getForecastDate();
   			String sortBy = capacityForecastSearchDTO.getSortBy();
			String sortOrder = capacityForecastSearchDTO.getSortOrder();
			String searchQuery = capacityForecastSearchDTO.getSearchQuery();
			Integer page = capacityForecastSearchDTO.getPage();
			Integer size = capacityForecastSearchDTO.getSize();

	        Specification<CapacityForecast> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, capacityForecastId, "capacityForecastId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, capacityPoolId, "capacityPoolId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, forecastDate, "forecastDate");
			
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<CapacityForecast> capacityForecasts = this.getAllCapacityForecasts(spec, pageable);
		
		//System.out.println(String.valueOf(capacityForecasts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(capacityForecasts.getTotalPages()));
		
		List<CapacityForecast> capacityForecastsList = capacityForecasts.getContent();
		
		CapacityForecastConvertCriteriaDTO convertCriteria = new CapacityForecastConvertCriteriaDTO();
		List<CapacityForecastDTO> capacityForecastDTOs = this.convertCapacityForecastsToCapacityForecastDTOs(capacityForecastsList,convertCriteria);
		
		CapacityForecastPageDTO capacityForecastPageDTO = new CapacityForecastPageDTO();
		capacityForecastPageDTO.setCapacityForecasts(capacityForecastDTOs);
		capacityForecastPageDTO.setTotalElements(capacityForecasts.getTotalElements());
		return ResponseEntity.ok(capacityForecastPageDTO);
	}

	public List<CapacityForecastDTO> convertCapacityForecastsToCapacityForecastDTOs(List<CapacityForecast> capacityForecasts, CapacityForecastConvertCriteriaDTO convertCriteria) {
		
		List<CapacityForecastDTO> capacityForecastDTOs = new ArrayList<CapacityForecastDTO>();
		
		for (CapacityForecast capacityForecast : capacityForecasts) {
			capacityForecastDTOs.add(convertCapacityForecastToCapacityForecastDTO(capacityForecast,convertCriteria));
		}
		
		return capacityForecastDTOs;

	}
	
	public CapacityForecastDTO convertCapacityForecastToCapacityForecastDTO(CapacityForecast capacityForecast, CapacityForecastConvertCriteriaDTO convertCriteria) {
		
		CapacityForecastDTO capacityForecastDTO = new CapacityForecastDTO();

		capacityForecastDTO.setCapacityForecastId(capacityForecast.getCapacityForecastId());

		capacityForecastDTO.setCapacityPoolId(capacityForecast.getCapacityPoolId());

		capacityForecastDTO.setForecastDate(capacityForecast.getForecastDate());

		capacityForecastDTO.setProjectedUsage(capacityForecast.getProjectedUsage());

		capacityForecastDTO.setProjectedAvailable(capacityForecast.getProjectedAvailable());
		
		return capacityForecastDTO;
	}

	public ResultDTO updateCapacityForecast(CapacityForecastDTO capacityForecastDTO, RequestDTO requestDTO) {
		
		CapacityForecast capacityForecast = capacityForecastDao.getById(capacityForecastDTO.getCapacityForecastId());
		
		capacityForecast.setCapacityForecastId(ControllerUtils.setValue(capacityForecast.getCapacityForecastId(), capacityForecastDTO.getCapacityForecastId()));
		
		capacityForecast.setCapacityPoolId(ControllerUtils.setValue(capacityForecast.getCapacityPoolId(), capacityForecastDTO.getCapacityPoolId()));
		
		capacityForecast.setForecastDate(ControllerUtils.setValue(capacityForecast.getForecastDate(), capacityForecastDTO.getForecastDate()));
		
		capacityForecast.setProjectedUsage(ControllerUtils.setValue(capacityForecast.getProjectedUsage(), capacityForecastDTO.getProjectedUsage()));
		
		capacityForecast.setProjectedAvailable(ControllerUtils.setValue(capacityForecast.getProjectedAvailable(), capacityForecastDTO.getProjectedAvailable()));

        capacityForecast = capacityForecastDao.save(capacityForecast);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CapacityForecastDTO getCapacityForecastDTOById(Integer capacityForecastId) {
	
		CapacityForecast capacityForecast = capacityForecastDao.getById(capacityForecastId);
		
		CapacityForecastConvertCriteriaDTO convertCriteria = new CapacityForecastConvertCriteriaDTO();
		return(this.convertCapacityForecastToCapacityForecastDTO(capacityForecast,convertCriteria));
	}

}
