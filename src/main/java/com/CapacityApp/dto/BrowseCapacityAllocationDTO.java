package com.CapacityApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCapacityAllocationDTO {

	private Integer ownerId;

	private Integer capacityAllocationId;

	private Integer capacityAllocationStatus;
	
	private Integer nextOrPrevious;
}

