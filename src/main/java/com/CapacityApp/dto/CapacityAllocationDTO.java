package com.CapacityApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class CapacityAllocationDTO {

	private Integer capacityAllocationId;

	private Integer capacityPoolId;

	private String consumerReference;

	private Double allocatedCapacity;

	private Date allocationDate;






}
