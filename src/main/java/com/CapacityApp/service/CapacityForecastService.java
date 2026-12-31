package com.CapacityApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.CapacityApp.domain.CapacityForecast;
import com.CapacityApp.dto.CapacityForecastDTO;
import com.CapacityApp.dto.CapacityForecastSearchDTO;
import com.CapacityApp.dto.CapacityForecastPageDTO;
import com.CapacityApp.dto.CapacityForecastConvertCriteriaDTO;
import com.CapacityApp.service.GenericService;
import com.CapacityApp.dto.common.RequestDTO;
import com.CapacityApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CapacityForecastService extends GenericService<CapacityForecast, Integer> {

	List<CapacityForecast> findAll();

	ResultDTO addCapacityForecast(CapacityForecastDTO capacityForecastDTO, RequestDTO requestDTO);

	ResultDTO updateCapacityForecast(CapacityForecastDTO capacityForecastDTO, RequestDTO requestDTO);

    Page<CapacityForecast> getAllCapacityForecasts(Pageable pageable);

    Page<CapacityForecast> getAllCapacityForecasts(Specification<CapacityForecast> spec, Pageable pageable);

	ResponseEntity<CapacityForecastPageDTO> getCapacityForecasts(CapacityForecastSearchDTO capacityForecastSearchDTO);
	
	List<CapacityForecastDTO> convertCapacityForecastsToCapacityForecastDTOs(List<CapacityForecast> capacityForecasts, CapacityForecastConvertCriteriaDTO convertCriteria);

	CapacityForecastDTO getCapacityForecastDTOById(Integer capacityForecastId);



	
}
