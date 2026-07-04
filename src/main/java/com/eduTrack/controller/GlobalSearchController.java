package com.eduTrack.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eduTrack.config.CustomException;
import com.eduTrack.constants.Constants;
import com.eduTrack.dto.GlobalSearchDTO;
import com.eduTrack.services.GlobalSearchSevice;
import com.google.gson.Gson;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@CrossOrigin(origins = "*")
@SecurityRequirement(name = "bearer-key")
@RequestMapping("/GlobalSearch")
public class GlobalSearchController {
	
	@Autowired
	GlobalSearchSevice globalSearchSevice;

	@PostMapping(path = "/globalsearch")
	public ResponseEntity<?> globalsearch(@RequestBody GlobalSearchDTO search) {
		try {
			return globalSearchSevice.globalsearch(search);
		} catch (CustomException e) {
			return ResponseEntity.unprocessableEntity().body(new Gson().toJson(e.getCustomMessage(e.getMessage(), Constants.ERROR)));
		}
	}

}
