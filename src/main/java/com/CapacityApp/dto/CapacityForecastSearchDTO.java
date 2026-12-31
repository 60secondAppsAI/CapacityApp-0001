package com.CapacityApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CapacityForecastSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer capacityForecastId;
	
	private Integer capacityPoolId;
	
	private Date forecastDate;
	
	private Double projectedUsage;
	
	private Double projectedAvailable;
	
}
