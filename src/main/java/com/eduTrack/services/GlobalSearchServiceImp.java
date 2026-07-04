package com.eduTrack.services;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.eduTrack.dto.GlobalSearchDTO;
import com.eduTrack.model.StudentBO;
import com.eduTrack.query.MasterDataMappingQuery;
import com.eduTrack.util.EntityManagerUtil;

@Service
public class GlobalSearchServiceImp implements GlobalSearchSevice ,MasterDataMappingQuery{
	
	@Autowired
	private EntityManagerUtil entityManagerUtil;

	@Override
	public ResponseEntity<?> globalsearch(GlobalSearchDTO search) {
		
		
		String sql = "";
		String str = "";
		switch (search.getKey()) {
		case 1:
			sql = studentDetailsQuery;


			if (search.getAllowedCampuses() != null || !search.getAllowedCampuses().isEmpty()) {
				search.allowedCampuses.add(search.getCampus());
				sql = studentDetailsQuery.replace("?1", ""
						+ search.getAllowedCampuses().stream().map(Object::toString).collect(Collectors.joining(", ")));
			}

			if (search.getStatus() == null) {
				search.setStatus("ALL");
			}

			// sql = studentSearchQuery.replace("?1", "" +
			// search.getAcademicId().toString().trim());

			if (search.getMobile_no() != 0) {
				str = " and ts.MOBILE_NO = '%" + search.getMobile_no() + "%'";
				sql += str;
			}

			if (search.getAdm_no() != null) {
				str = " and ts.ADM_NO = '" + search.getAdm_no() + "' ";
				sql += str;
			}

			if (search.getStudentName() != null) {
				str = " and ts.NAME LIKE '%" + search.getStudentName() + "%' ";
				sql += str;
			}
			if (search.getSurname() != null) {
				str = " and ts.SURNAME LIKE'%" + search.getSurname() + "%' ";
				sql += str;
			}
			if (search.getParentName() != null) {
				str = " and tp.PARENT_NAME LIKE '%" + search.getParentName() + "%' ";
				sql += str;
			}

			if (search.getStatus() != null) {
				str = " and ts.ACADEMIC_STATUS LIKE '%" + search.getStatus() + "%' ";
				sql += str;
			}

			if (search.getCity() != null) {
				str = " and ts.CITY_ID  = " + search.getCity() + " ";
				sql += str;
			}

			if (search.getState() != null) {
				str = " and tc.STATE_ID  = " + search.getState() + " ";
				sql += str;
			}

			str = "order by ts.ADM_NO desc  ";
			sql += str;

			break;

		case 2:
			sql = applicationSalesQuery;

			if (search.getAdm_no() == null) {
				str = " and ta.academic_id =  " + search.getAcademicId() + " ";
				sql += str;
			}

			if (search.getAdm_no() != null) {
				str = "and ta.APP_NO  =  " + search.getAdm_no() + "  ";
				sql += str;
			}

//			if (search.getAcademicId() != null) {
//				str = " and ta.academic_id =  " + search.getAcademicId() + " ";
//				sql += str;
//			}

			if (search.getMobile_no() != 0) {
				str = " and ta.MOBILE_NO = " + search.getMobile_no() + " ";
				sql += str;
			}
			if (search.getStudentName() != null) {
				str = " and ta.STUDENT_NAME LIKE '%" + search.getStudentName() + "%' ";
				sql += str;
			}
			if (search.getSurname() != null) {
				str = " and ta.STUDENT_SURNAME LIKE '%" + search.getSurname() + "%'";
				sql += str;
			}
			if (search.getParentName() != null) {
				str = " and ta.PARENT_NAME LIKE '%" + search.getParentName() + "%' ";
				sql += str;
			}

		 
	

			// return sql;

			break;

		default:
			break;
		}

		return entityManagerUtil.getQueryResultEntity(sql + "LIMIT 0,10");
	}
 
}
