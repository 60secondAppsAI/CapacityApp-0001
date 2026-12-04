package com.CapacityApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCapacityPoolDTO {

	private Integer ownerId;

	private Integer capacityPoolId;

	private Integer capacityPoolStatus;
	
	private Integer nextOrPrevious;
}

