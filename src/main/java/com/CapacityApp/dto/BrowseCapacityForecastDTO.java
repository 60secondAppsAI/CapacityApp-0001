package com.CapacityApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCapacityForecastDTO {

	private Integer ownerId;

	private Integer capacityForecastId;

	private Integer capacityForecastStatus;
	
	private Integer nextOrPrevious;
}

