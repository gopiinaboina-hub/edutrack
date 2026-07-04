package com.eduTrack.dto;

import java.util.List;

public class GlobalSearchDTO {
	
	private Integer key;

	public Integer getKey() {
		return key;
	}

	public void setKey(Integer key) {
		this.key = key;
	}

	private String studentName;

	private String parentName;

	private String surname;

	private String adm_no;

	private long mobile_no;

	private Integer academicId;

	private String employeeName;

	private String designation;

	private String employeeId;

	private String payrollId;

	private String campusName;

	private String appNo;

	private long acdNo;

	private long applNo;

	public List<Long> allowedCampuses;

	private Long state;

	private Long city;

	private Long campus;

	private String status;

	private String keys;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getState() {
		return state;
	}

	public void setState(Long state) {
		this.state = state;
	}

	public Long getCity() {
		return city;
	}

	public void setCity(Long city) {
		this.city = city;
	}

	public Long getCampus() {
		return campus;
	}

	public void setCampus(Long campus) {
		this.campus = campus;
	}

	public long getAcdNo() {
		return acdNo;
	}

	public void setAcdNo(long acdNo) {
		this.acdNo = acdNo;
	}

	public long getApplNo() {
		return applNo;
	}

	public void setApplNo(long applNo) {
		this.applNo = applNo;
	}

	public String getPayrollId() {
		return payrollId;
	}

	public void setPayrollId(String payrollId) {
		this.payrollId = payrollId;
	}

	public String getAppNo() {
		return appNo;
	}

	public void setAppNo(String appNo) {
		this.appNo = appNo;
	}

	public String getCampusName() {
		return campusName;
	}

	public void setCampusName(String campusName) {
		this.campusName = campusName;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getParentName() {
		return parentName;
	}

	public void setParentName(String parentName) {
		this.parentName = parentName;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public String getAdm_no() {
		return adm_no;
	}

	public void setAdm_no(String adm_no) {
		this.adm_no = adm_no;
	}

	public long getMobile_no() {
		return mobile_no;
	}

	public void setMobile_no(long mobile_no) {
		this.mobile_no = mobile_no;
	}

	public Integer getAcademicId() {
		return academicId;
	}

	public void setAcademicId(Integer academicId) {
		this.academicId = academicId;
	}

	public List<Long> getAllowedCampuses() {
		return allowedCampuses;
	}

	public void setAllowedCampuses(List<Long> allowedCampuses) {
		this.allowedCampuses = allowedCampuses;
	}

	public String getKeys() {
		return keys;
	}

	public void setKeys(String keys) {
		this.keys = keys;
	}


}
