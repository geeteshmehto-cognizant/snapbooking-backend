package com.cts.bookingService.config;


import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "USER-SERVICE")
public class OpenFeignClientUserService {
}
