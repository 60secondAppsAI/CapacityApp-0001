package com.CapacityApp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="capacity_pools")
@Getter @Setter @NoArgsConstructor
public class CapacityPool {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="capacity_pool_id")
	private Integer capacityPoolId;
    
  	@Column(name="name")
	private String name;
    
  	@Column(name="capacity_type")
	private String capacityType;
    
  	@Column(name="total_capacity")
	private Double totalCapacity;
    
  	@Column(name="unit")
	private String unit;
    

}
