CREATE DATABASE IF NOT EXISTS CapacityApp;

CREATE TABLE CapacityApp.capacity_pools (
    `capacity_pool_id` INT AUTO_INCREMENT,
    `name` VARCHAR(255),
    `capacity_type` VARCHAR(255),
    `total_capacity` DOUBLE,
    `unit` VARCHAR(255),
PRIMARY KEY (capacity_pool_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE CapacityApp.capacity_allocations (
    `capacity_allocation_id` INT AUTO_INCREMENT,
    `capacity_pool_id` INT,
    `consumer_reference` VARCHAR(255),
    `allocated_capacity` DOUBLE,
    `allocation_date` DATETIME,
PRIMARY KEY (capacity_allocation_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE CapacityApp.capacity_forecasts (
    `capacity_forecast_id` INT AUTO_INCREMENT,
    `capacity_pool_id` INT,
    `forecast_date` DATETIME,
    `projected_usage` DOUBLE,
    `projected_available` DOUBLE,
PRIMARY KEY (capacity_forecast_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

USE drcvelocity;
