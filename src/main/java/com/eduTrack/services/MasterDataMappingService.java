package com.eduTrack.services;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface MasterDataMappingService  {

	ResponseEntity<?> getStates();

	ResponseEntity<?> getDistricts(Long stateId);

	ResponseEntity<?> getSchoolType();

}
