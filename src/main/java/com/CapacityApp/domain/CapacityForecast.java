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
@Table(name="capacity_forecasts")
@Getter @Setter @NoArgsConstructor
public class CapacityForecast {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="capacity_forecast_id")
	private Integer capacityForecastId;
    
  	@Column(name="capacity_pool_id")
	private Integer capacityPoolId;
    
  	@Column(name="forecast_date")
	private Date forecastDate;
    
  	@Column(name="projected_usage")
	private Double projectedUsage;
    
  	@Column(name="projected_available")
	private Double projectedAvailable;
    

}
