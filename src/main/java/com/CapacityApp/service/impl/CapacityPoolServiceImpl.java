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
import com.CapacityApp.dao.CapacityPoolDAO;
import com.CapacityApp.domain.CapacityPool;
import com.CapacityApp.dto.CapacityPoolDTO;
import com.CapacityApp.dto.CapacityPoolSearchDTO;
import com.CapacityApp.dto.CapacityPoolPageDTO;
import com.CapacityApp.dto.CapacityPoolConvertCriteriaDTO;
import com.CapacityApp.dto.common.RequestDTO;
import com.CapacityApp.dto.common.ResultDTO;
import com.CapacityApp.service.CapacityPoolService;
import com.CapacityApp.util.ControllerUtils;


@Service
public class CapacityPoolServiceImpl extends GenericServiceImpl<CapacityPool, Integer> implements CapacityPoolService {

    private final static Logger logger = LoggerFactory.getLogger(CapacityPoolServiceImpl.class);

	@Autowired
	CapacityPoolDAO capacityPoolDao;

	

	@Override
	public GenericDAO<CapacityPool, Integer> getDAO() {
		return (GenericDAO<CapacityPool, Integer>) capacityPoolDao;
	}
	
	public List<CapacityPool> findAll () {
		List<CapacityPool> capacityPools = capacityPoolDao.findAll();
		
		return capacityPools;	
		
	}

	public ResultDTO addCapacityPool(CapacityPoolDTO capacityPoolDTO, RequestDTO requestDTO) {

		CapacityPool capacityPool = new CapacityPool();

		capacityPool.setCapacityPoolId(capacityPoolDTO.getCapacityPoolId());

		capacityPool.setName(capacityPoolDTO.getName());

		capacityPool.setCapacityType(capacityPoolDTO.getCapacityType());

		capacityPool.setTotalCapacity(capacityPoolDTO.getTotalCapacity());

		capacityPool.setUnit(capacityPoolDTO.getUnit());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		capacityPool = capacityPoolDao.save(capacityPool);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CapacityPool> getAllCapacityPools(Pageable pageable) {
		return capacityPoolDao.findAll(pageable);
	}

	public Page<CapacityPool> getAllCapacityPools(Specification<CapacityPool> spec, Pageable pageable) {
		return capacityPoolDao.findAll(spec, pageable);
	}

	public ResponseEntity<CapacityPoolPageDTO> getCapacityPools(CapacityPoolSearchDTO capacityPoolSearchDTO) {
	
			Integer capacityPoolId = capacityPoolSearchDTO.getCapacityPoolId(); 
 			String name = capacityPoolSearchDTO.getName(); 
 			String capacityType = capacityPoolSearchDTO.getCapacityType(); 
  			String unit = capacityPoolSearchDTO.getUnit(); 
 			String sortBy = capacityPoolSearchDTO.getSortBy();
			String sortOrder = capacityPoolSearchDTO.getSortOrder();
			String searchQuery = capacityPoolSearchDTO.getSearchQuery();
			Integer page = capacityPoolSearchDTO.getPage();
			Integer size = capacityPoolSearchDTO.getSize();

	        Specification<CapacityPool> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, capacityPoolId, "capacityPoolId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, capacityType, "capacityType"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, unit, "unit"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("capacityType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("unit")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<CapacityPool> capacityPools = this.getAllCapacityPools(spec, pageable);
		
		//System.out.println(String.valueOf(capacityPools.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(capacityPools.getTotalPages()));
		
		List<CapacityPool> capacityPoolsList = capacityPools.getContent();
		
		CapacityPoolConvertCriteriaDTO convertCriteria = new CapacityPoolConvertCriteriaDTO();
		List<CapacityPoolDTO> capacityPoolDTOs = this.convertCapacityPoolsToCapacityPoolDTOs(capacityPoolsList,convertCriteria);
		
		CapacityPoolPageDTO capacityPoolPageDTO = new CapacityPoolPageDTO();
		capacityPoolPageDTO.setCapacityPools(capacityPoolDTOs);
		capacityPoolPageDTO.setTotalElements(capacityPools.getTotalElements());
		return ResponseEntity.ok(capacityPoolPageDTO);
	}

	public List<CapacityPoolDTO> convertCapacityPoolsToCapacityPoolDTOs(List<CapacityPool> capacityPools, CapacityPoolConvertCriteriaDTO convertCriteria) {
		
		List<CapacityPoolDTO> capacityPoolDTOs = new ArrayList<CapacityPoolDTO>();
		
		for (CapacityPool capacityPool : capacityPools) {
			capacityPoolDTOs.add(convertCapacityPoolToCapacityPoolDTO(capacityPool,convertCriteria));
		}
		
		return capacityPoolDTOs;

	}
	
	public CapacityPoolDTO convertCapacityPoolToCapacityPoolDTO(CapacityPool capacityPool, CapacityPoolConvertCriteriaDTO convertCriteria) {
		
		CapacityPoolDTO capacityPoolDTO = new CapacityPoolDTO();

		capacityPoolDTO.setCapacityPoolId(capacityPool.getCapacityPoolId());

		capacityPoolDTO.setName(capacityPool.getName());

		capacityPoolDTO.setCapacityType(capacityPool.getCapacityType());

		capacityPoolDTO.setTotalCapacity(capacityPool.getTotalCapacity());

		capacityPoolDTO.setUnit(capacityPool.getUnit());
		
		return capacityPoolDTO;
	}

	public ResultDTO updateCapacityPool(CapacityPoolDTO capacityPoolDTO, RequestDTO requestDTO) {
		
		CapacityPool capacityPool = capacityPoolDao.getById(capacityPoolDTO.getCapacityPoolId());
		
		capacityPool.setCapacityPoolId(ControllerUtils.setValue(capacityPool.getCapacityPoolId(), capacityPoolDTO.getCapacityPoolId()));
		
		capacityPool.setName(ControllerUtils.setValue(capacityPool.getName(), capacityPoolDTO.getName()));
		
		capacityPool.setCapacityType(ControllerUtils.setValue(capacityPool.getCapacityType(), capacityPoolDTO.getCapacityType()));
		
		capacityPool.setTotalCapacity(ControllerUtils.setValue(capacityPool.getTotalCapacity(), capacityPoolDTO.getTotalCapacity()));
		
		capacityPool.setUnit(ControllerUtils.setValue(capacityPool.getUnit(), capacityPoolDTO.getUnit()));

        capacityPool = capacityPoolDao.save(capacityPool);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CapacityPoolDTO getCapacityPoolDTOById(Integer capacityPoolId) {
	
		CapacityPool capacityPool = capacityPoolDao.getById(capacityPoolId);
		
		CapacityPoolConvertCriteriaDTO convertCriteria = new CapacityPoolConvertCriteriaDTO();
		return(this.convertCapacityPoolToCapacityPoolDTO(capacityPool,convertCriteria));
	}

}
