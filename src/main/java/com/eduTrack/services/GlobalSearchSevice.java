package com.eduTrack.services;

import org.springframework.http.ResponseEntity;

import com.eduTrack.dto.GlobalSearchDTO;

public interface GlobalSearchSevice {
	
	public ResponseEntity<?> globalsearch(GlobalSearchDTO search);

}
