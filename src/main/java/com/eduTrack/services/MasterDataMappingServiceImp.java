package com.eduTrack.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.eduTrack.query.MasterDataMappingQuery;
import com.eduTrack.util.EntityManagerUtil;


@Service
public class MasterDataMappingServiceImp  implements MasterDataMappingService,MasterDataMappingQuery {
	
	@Autowired
	protected EntityManagerUtil entityManagerUtil;

	@Override
	public ResponseEntity<?> getStates() {
		String sql = commState;
		return entityManagerUtil.getQueryResultEntity(sql);
	}

	@Override
	public ResponseEntity<?> getDistricts(Long stateId) {
		String sql = commdistricts;
		return entityManagerUtil.getQueryResultEntity(sql.replace("?1", "" + stateId));
	}

	

	@Override
	public ResponseEntity<?> getSchoolType() {
		// TODO Auto-generated method stub
		return null;
	}

}
