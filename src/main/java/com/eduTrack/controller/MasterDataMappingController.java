package com.eduTrack.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eduTrack.config.CustomException;
import com.eduTrack.constants.Constants;
import com.eduTrack.services.MasterDataMappingService;
import com.google.gson.Gson;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@CrossOrigin(origins = "*")
@SecurityRequirement(name = "bearer-key")
@RequestMapping("/masterData")
public class MasterDataMappingController {
	
	@Autowired
	MasterDataMappingService masterDataMappingService;
	

	@GetMapping(path = "/getStates")
	public ResponseEntity<?> states() {

		try {
			return masterDataMappingService.getStates();

		} catch (CustomException e) {
			return ResponseEntity.internalServerError()
					.body(new Gson().toJson(e.getCustomMessage(e.getMessage(), Constants.ERROR)));
		}
	}

	@GetMapping(path = "/getDistricts")
	public ResponseEntity<?> district(@Param("stateId") Long stateId) {

		try {
			return masterDataMappingService.getDistricts(stateId);
		} catch (CustomException e) {
			return ResponseEntity.internalServerError()
					.body(new Gson().toJson(e.getCustomMessage(e.getMessage(), Constants.ERROR)));
		}
	}

	@GetMapping(path = "/getSchoolType")
	public ResponseEntity<?> schoolType() {

		try {
			return masterDataMappingService.getSchoolType();
		} catch (CustomException e) {
			return ResponseEntity.internalServerError()
					.body(new Gson().toJson(e.getCustomMessage(e.getMessage(), Constants.ERROR)));
		}
	}

}
